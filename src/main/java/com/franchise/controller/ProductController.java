package com.franchise.controller;

import com.franchise.dto.MaxStockProductDTO;
import com.franchise.dto.UpdateNameRequest;
import com.franchise.dto.UpdateStockRequest;
import com.franchise.model.Product;
import com.franchise.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    
    @Autowired
    private ProductService productService;
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Product> createProduct(@Valid @RequestBody Product product) {
        return productService.createProduct(product);
    }
    
    @PatchMapping("/{id}/name")
    public Mono<Product> updateProductName(@PathVariable Long id, 
                                          @Valid @RequestBody UpdateNameRequest request) {
        return productService.updateProductName(id, request.getName());
    }
    
    @PatchMapping("/{id}/stock")
    public Mono<Product> updateProductStock(@PathVariable Long id, 
                                           @Valid @RequestBody UpdateStockRequest request) {
        return productService.updateProductStock(id, request.getStock());
    }
    
    @DeleteMapping("/branch/{branchId}/{productId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteProduct(@PathVariable Long branchId, 
                                   @PathVariable Long productId) {
        return productService.deleteProduct(branchId, productId);
    }
    
    @GetMapping("/branch/{branchId}")
    public Flux<Product> getProductsByBranch(@PathVariable Long branchId) {
        return productService.getProductsByBranchId(branchId);
    }
    
    @GetMapping("/{id}")
    public Mono<Product> getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }
    
    @GetMapping("/franchise/{franchiseId}/max-stock")
    public Flux<MaxStockProductDTO> getMaxStockProductsByFranchise(@PathVariable Long franchiseId) {
        return productService.getMaxStockProductsByFranchise(franchiseId);
    }
    
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }
}