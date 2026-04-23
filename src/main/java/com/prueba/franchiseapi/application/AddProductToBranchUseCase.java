package com.prueba.franchiseapi.application;

import com.prueba.franchiseapi.domain.Branch;
import com.prueba.franchiseapi.domain.Franchise;
import com.prueba.franchiseapi.domain.Product;
import com.prueba.franchiseapi.infrastructure.repository.FranchiseRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.ArrayList;

@Service
public class AddProductToBranchUseCase {

    private final FranchiseRepository franchiseRepository;

    public AddProductToBranchUseCase(FranchiseRepository franchiseRepository) {
        this.franchiseRepository = franchiseRepository;
    }

    public Mono<Franchise> execute(String franchiseId, String branchName, Product product) {
        return franchiseRepository.findById(franchiseId)
                .flatMap(franchise -> {
                    for (Branch branch : franchise.getBranches()) {
                        if (branch.getName().equalsIgnoreCase(branchName)) {

                            if (branch.getProducts() == null) {
                                branch.setProducts(new ArrayList<>());
                            }

                            branch.getProducts().add(product);
                        }
                    }
                    return franchiseRepository.save(franchise);
                });
    }
}