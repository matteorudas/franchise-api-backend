package com.prueba.franchiseapi.application;

import com.prueba.franchiseapi.domain.Branch;
import com.prueba.franchiseapi.domain.Product;
import com.prueba.franchiseapi.infrastructure.repository.FranchiseRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.Comparator;

@Service
public class GetTopStockProductUseCase {

    private final FranchiseRepository franchiseRepository;

    public GetTopStockProductUseCase(FranchiseRepository franchiseRepository) {
        this.franchiseRepository = franchiseRepository;
    }

    public Mono<String> execute(String franchiseId) {
        return franchiseRepository.findById(franchiseId)
                .map(franchise -> {
                    StringBuilder result = new StringBuilder();

                    for (Branch branch : franchise.getBranches()) {
                        if (branch.getProducts() != null && !branch.getProducts().isEmpty()) {

                            branch.getProducts().stream()
                                    .max(Comparator.comparingInt(Product::getStock))
                                    .ifPresent(product -> result.append("Sucursal: ")
                                            .append(branch.getName())
                                            .append(" -> Producto: ")
                                            .append(product.getName())
                                            .append(" (Stock: ")
                                            .append(product.getStock())
                                            .append(")\n"));
                        }
                    }

                    if (result.length() == 0) {
                        return "No hay productos registrados en las sucursales";
                    }

                    return result.toString();
                })
                .defaultIfEmpty("Franquicia no encontrada");
    }
}