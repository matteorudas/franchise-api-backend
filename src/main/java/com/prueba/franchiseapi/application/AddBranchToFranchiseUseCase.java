package com.prueba.franchiseapi.application;

import com.prueba.franchiseapi.domain.Branch;
import com.prueba.franchiseapi.domain.Franchise;
import com.prueba.franchiseapi.infrastructure.repository.FranchiseRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.ArrayList;

@Service
public class AddBranchToFranchiseUseCase {

    private final FranchiseRepository franchiseRepository;

    public AddBranchToFranchiseUseCase(FranchiseRepository franchiseRepository) {
        this.franchiseRepository = franchiseRepository;
    }

    public Mono<Franchise> execute(String franchiseId, Branch branch) {
        return franchiseRepository.findById(franchiseId)
                .flatMap(franchise -> {
                    if (franchise.getBranches() == null) {
                        franchise.setBranches(new ArrayList<>());
                    }
                    franchise.getBranches().add(branch);
                    return franchiseRepository.save(franchise);
                });
    }
}