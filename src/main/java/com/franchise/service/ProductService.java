package com.franchise.service;

import com.franchise.dto.MaxStockProductDTO;
import com.franchise.model.Product;
import com.franchise.repository.BranchRepository;
import com.franchise.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private BranchRepository branchRepository;
    
    @Autowired
    private DatabaseClient databaseClient;
    
    public Mono<Product> createProduct(Product product) {
        return branchRepository.findById(product.getBranchId())
                .switchIfEmpty(Mono.error(new RuntimeException("Branch not found with id: " + product.getBranchId())))
                .then(productRepository.findByBranchIdAndName(product.getBranchId(), product.getName()))
                .flatMap(existing -> 
                    Mono.<Product>error(new RuntimeException("Product with name '" + product.getName() + "' already exists in this branch"))
                )
                .switchIfEmpty(productRepository.save(product));
    }
    
    public Mono<Product> updateProductName(Long id, String name) {
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Product not found with id: " + id)))
                .flatMap(product -> productRepository.updateName(id, name)
                        .then(productRepository.findById(id)));
    }
    
    public Mono<Product> updateProductStock(Long id, Integer stock) {
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Product not found with id: " + id)))
                .flatMap(product -> productRepository.updateStock(id, stock)
                        .then(productRepository.findById(id)));
    }
    
    public Mono<Void> deleteProduct(Long branchId, Long productId) {
        return productRepository.deleteByBranchIdAndProductId(branchId, productId)
                .flatMap(rows -> rows > 0 ? Mono.empty() : Mono.error(new RuntimeException("Product not found")));
    }
    
    public Flux<Product> getProductsByBranchId(Long branchId) {
        return productRepository.findByBranchId(branchId);
    }
    
    public Mono<Product> getProductById(Long id) {
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Product not found with id: " + id)));
    }
    
    public Flux<MaxStockProductDTO> getMaxStockProductsByFranchise(Long franchiseId) {
        String query = """
            SELECT b.name as branchName, b.id as branchId, p.name as productName, 
                   p.id as productId, p.stock as stock
            FROM branches b
            JOIN products p ON b.id = p.branch_id
            WHERE b.franchise_id = :franchiseId
            AND p.stock = (
                SELECT MAX(p2.stock) 
                FROM products p2 
                WHERE p2.branch_id = b.id
            )
            ORDER BY b.name
            """;
        
        return databaseClient.sql(query)
                .bind("franchiseId", franchiseId)
                .map((row, metadata) -> new MaxStockProductDTO(
                    row.get("branchName", String.class),
                    row.get("productName", String.class),
                    row.get("stock", Integer.class),
                    row.get("branchId", Long.class),
                    row.get("productId", Long.class)
                ))
                .all();
    }
}