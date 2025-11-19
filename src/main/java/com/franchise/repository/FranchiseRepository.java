package com.franchise.repository;

import com.franchise.model.Franchise;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface FranchiseRepository extends ReactiveCrudRepository<Franchise, Long> {
    
    @Query("UPDATE franchises SET name = :name WHERE id = :id")
    Mono<Integer> updateName(Long id, String name);
    
    Mono<Franchise> findByName(String name);
}