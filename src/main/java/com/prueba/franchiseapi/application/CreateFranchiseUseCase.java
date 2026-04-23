package com.prueba.franchiseapi.application;

import com.prueba.franchiseapi.domain.Franchise;
import com.prueba.franchiseapi.infrastructure.repository.FranchiseRepository;
import reactor.core.publisher.Mono;
import org.springframework.stereotype.Service;

@Service
public class CreateFranchiseUseCase {

    private final FranchiseRepository franchiseRepository;

    public CreateFranchiseUseCase(FranchiseRepository franchiseRepository) {
        this.franchiseRepository = franchiseRepository;
    }

    public Mono<Franchise> execute(Franchise franchise) {
        return franchiseRepository.save(franchise);
    }
}