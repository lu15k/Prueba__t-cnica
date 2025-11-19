package com.franchise.dto;

public class MaxStockProductDTO {
    private String branchName;
    private String productName;
    private Integer stock;
    private Long branchId;
    private Long productId;
    
    public MaxStockProductDTO() {}
    
    public MaxStockProductDTO(String branchName, String productName, Integer stock, 
                             Long branchId, Long productId) {
        this.branchName = branchName;
        this.productName = productName;
        this.stock = stock;
        this.branchId = branchId;
        this.productId = productId;
    }
    
    // Getters and Setters
    public String getBranchName() { return branchName; }
    public void setBranchName(String branchName) { this.branchName = branchName; }
    
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
    
    public Long getBranchId() { return branchId; }
    public void setBranchId(Long branchId) { this.branchId = branchId; }
    
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    
    @Override
    public String toString() {
        return "MaxStockProductDTO{" +
                "branchName='" + branchName + '\'' +
                ", productName='" + productName + '\'' +
                ", stock=" + stock +
                ", branchId=" + branchId +
                ", productId=" + productId +
                '}';
    }
}