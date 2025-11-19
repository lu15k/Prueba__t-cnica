package com.franchise.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;

@Table("branches")
public class Branch {
    
    @Id
    private Long id;
    
    @Column("name")
    private String name;
    
    @Column("franchise_id")
    private Long franchiseId;
    
    public Branch() {}
    
    public Branch(String name, Long franchiseId) {
        this.name = name;
        this.franchiseId = franchiseId;
    }
    
    public Branch(Long id, String name, Long franchiseId) {
        this.id = id;
        this.name = name;
        this.franchiseId = franchiseId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public Long getFranchiseId() { return franchiseId; }
    public void setFranchiseId(Long franchiseId) { this.franchiseId = franchiseId; }
    
    @Override
    public String toString() {
        return "Branch{id=" + id + ", name='" + name + "', franchiseId=" + franchiseId + "}";
    }
}