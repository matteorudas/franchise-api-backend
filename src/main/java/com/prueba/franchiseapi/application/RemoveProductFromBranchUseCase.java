package com.prueba.franchiseapi.application;

import com.prueba.franchiseapi.domain.Branch;
import com.prueba.franchiseapi.domain.Franchise;
import com.prueba.franchiseapi.infrastructure.repository.FranchiseRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class RemoveProductFromBranchUseCase {

    private final FranchiseRepository franchiseRepository;

    public RemoveProductFromBranchUseCase(FranchiseRepository franchiseRepository) {
        this.franchiseRepository = franchiseRepository;
    }

    public Mono<Franchise> execute(String franchiseId, String branchName, String productName) {
        return franchiseRepository.findById(franchiseId)
                .flatMap(franchise -> {
                    for (Branch branch : franchise.getBranches()) {
                        if (branch.getName().equalsIgnoreCase(branchName)) {

                            if (branch.getProducts() != null) {
                                branch.getProducts().removeIf(product ->
                                        product.getName().equalsIgnoreCase(productName)
                                );
                            }
                        }
                    }
                    return franchiseRepository.save(franchise);
                });
    }
}