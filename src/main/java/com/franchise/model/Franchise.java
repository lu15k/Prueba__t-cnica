package com.franchise.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;

@Table("franchises")
public class Franchise {
    
    @Id
    private Long id;
    
    @Column("name")
    private String name;
    
    // Constructors
    public Franchise() {}
    
    public Franchise(String name) {
        this.name = name;
    }
    
    public Franchise(Long id, String name) {
        this.id = id;
        this.name = name;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    @Override
    public String toString() {
        return "Franchise{id=" + id + ", name='" + name + "'}";
    }
}