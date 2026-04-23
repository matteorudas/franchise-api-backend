package com.prueba.franchiseapi.infrastructure.repository;

import com.prueba.franchiseapi.domain.Franchise;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FranchiseRepository extends ReactiveMongoRepository<Franchise, String> {
}