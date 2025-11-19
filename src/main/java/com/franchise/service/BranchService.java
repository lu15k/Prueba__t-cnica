package com.franchise.service;

import com.franchise.model.Branch;
import com.franchise.repository.BranchRepository;
import com.franchise.repository.FranchiseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class BranchService {
    
    @Autowired
    private BranchRepository branchRepository;
    
    @Autowired
    private FranchiseRepository franchiseRepository;
    
    public Mono<Branch> createBranch(Branch branch) {
        return franchiseRepository.findById(branch.getFranchiseId())
                .switchIfEmpty(Mono.error(new RuntimeException("Franchise not found with id: " + branch.getFranchiseId())))
                .then(branchRepository.findByFranchiseIdAndName(branch.getFranchiseId(), branch.getName()))
                .flatMap(existing -> 
                    Mono.<Branch>error(new RuntimeException("Branch with name '" + branch.getName() + "' already exists in this franchise"))
                )
                .switchIfEmpty(branchRepository.save(branch));
    }
    
    public Mono<Branch> updateBranchName(Long id, String name) {
        return branchRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Branch not found with id: " + id)))
                .flatMap(branch -> branchRepository.updateName(id, name)
                        .then(branchRepository.findById(id)));
    }
    
    public Flux<Branch> getBranchesByFranchiseId(Long franchiseId) {
        return branchRepository.findByFranchiseId(franchiseId);
    }
    
    public Mono<Branch> getBranchById(Long id) {
        return branchRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Branch not found with id: " + id)));
    }
}