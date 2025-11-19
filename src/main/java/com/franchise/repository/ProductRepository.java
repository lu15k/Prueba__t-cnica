package com.franchise.repository;

import com.franchise.model.Product;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductRepository extends ReactiveCrudRepository<Product, Long> {
    
    @Query("UPDATE products SET name = :name WHERE id = :id")
    Mono<Integer> updateName(Long id, String name);
    
    @Query("UPDATE products SET stock = :stock WHERE id = :id")
    Mono<Integer> updateStock(Long id, Integer stock);
    
    Flux<Product> findByBranchId(Long branchId);
    
    @Query("SELECT * FROM products WHERE branch_id = :branchId AND name = :name")
    Mono<Product> findByBranchIdAndName(Long branchId, String name);
    
    @Query("DELETE FROM products WHERE branch_id = :branchId AND id = :productId")
    Mono<Integer> deleteByBranchIdAndProductId(Long branchId, Long productId);
}