package com.franchise.controller;

import com.franchise.dto.UpdateNameRequest;
import com.franchise.model.Branch;
import com.franchise.service.BranchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/branches")
public class BranchController {
    
    @Autowired
    private BranchService branchService;
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Branch> createBranch(@Valid @RequestBody Branch branch) {
        return branchService.createBranch(branch);
    }
    
    @PatchMapping("/{id}")
    public Mono<Branch> updateBranchName(@PathVariable Long id, 
                                        @Valid @RequestBody UpdateNameRequest request) {
        return branchService.updateBranchName(id, request.getName());
    }
    
    @GetMapping("/franchise/{franchiseId}")
    public Flux<Branch> getBranchesByFranchise(@PathVariable Long franchiseId) {
        return branchService.getBranchesByFranchiseId(franchiseId);
    }
    
    @GetMapping("/{id}")
    public Mono<Branch> getBranchById(@PathVariable Long id) {
        return branchService.getBranchById(id);
    }
    
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }
}