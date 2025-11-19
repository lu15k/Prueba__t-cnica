package com.franchise.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;

@Table("products")
public class Product {
    
    @Id
    private Long id;
    
    @Column("name")
    private String name;
    
    @Column("stock")
    private Integer stock;
    
    @Column("branch_id")
    private Long branchId;
    
    // Constructors
    public Product() {}
    
    public Product(String name, Integer stock, Long branchId) {
        this.name = name;
        this.stock = stock;
        this.branchId = branchId;
    }
    
    public Product(Long id, String name, Integer stock, Long branchId) {
        this.id = id;
        this.name = name;
        this.stock = stock;
        this.branchId = branchId;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
    
    public Long getBranchId() { return branchId; }
    public void setBranchId(Long branchId) { this.branchId = branchId; }
    
    @Override
    public String toString() {
        return "Product{id=" + id + ", name='" + name + "', stock=" + stock + ", branchId=" + branchId + "}";
    }
}