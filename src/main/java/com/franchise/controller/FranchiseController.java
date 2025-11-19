package com.franchise.controller;

import com.franchise.dto.UpdateNameRequest;
import com.franchise.model.Franchise;
import com.franchise.service.FranchiseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/franchises")
public class FranchiseController {
    
    @Autowired
    private FranchiseService franchiseService;
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Franchise> createFranchise(@Valid @RequestBody Franchise franchise) {
        return franchiseService.createFranchise(franchise);
    }
    
    @PatchMapping("/{id}")
    public Mono<Franchise> updateFranchiseName(@PathVariable Long id, 
                                              @Valid @RequestBody UpdateNameRequest request) {
        return franchiseService.updateFranchiseName(id, request.getName());
    }
    
    @GetMapping("/{id}")
    public Mono<Franchise> getFranchiseById(@PathVariable Long id) {
        return franchiseService.getFranchiseById(id);
    }
    
    @GetMapping
    public Flux<Franchise> getAllFranchises() {
        return franchiseService.getAllFranchises();
    }
    
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }
}