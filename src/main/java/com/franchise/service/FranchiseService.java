package com.franchise.service;

import com.franchise.model.Franchise;
import com.franchise.repository.FranchiseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class FranchiseService {
    
    @Autowired
    private FranchiseRepository franchiseRepository;
    
    public Mono<Franchise> createFranchise(Franchise franchise) {
        return franchiseRepository.findByName(franchise.getName())
                .flatMap(existing -> 
                    Mono.<Franchise>error(new RuntimeException("Franchise with name '" + franchise.getName() + "' already exists"))
                )
                .switchIfEmpty(franchiseRepository.save(franchise));
    }
    
    public Mono<Franchise> updateFranchiseName(Long id, String name) {
        return franchiseRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Franchise not found with id: " + id)))
                .flatMap(franchise -> franchiseRepository.updateName(id, name)
                        .then(franchiseRepository.findById(id)));
    }
    
    public Mono<Franchise> getFranchiseById(Long id) {
        return franchiseRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Franchise not found with id: " + id)));
    }
    
    public Flux<Franchise> getAllFranchises() {
        return franchiseRepository.findAll();
    }
}