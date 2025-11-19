package com.franchise.repository;

import com.franchise.model.Branch;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BranchRepository extends ReactiveCrudRepository<Branch, Long> {
    
    @Query("UPDATE branches SET name = :name WHERE id = :id")
    Mono<Integer> updateName(Long id, String name);
    
    Flux<Branch> findByFranchiseId(Long franchiseId);
    
    @Query("SELECT * FROM branches WHERE franchise_id = :franchiseId AND name = :name")
    Mono<Branch> findByFranchiseIdAndName(Long franchiseId, String name);
}