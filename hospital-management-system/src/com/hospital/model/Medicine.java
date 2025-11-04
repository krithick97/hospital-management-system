package com.hospital.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Medicine {
    private int medicineId;
    private String medicineName;
    private String manufacturer;
    private String category;
    private BigDecimal unitPrice;
    private int stockQuantity;
    private LocalDate expiryDate;
    
    public Medicine() {}
    
    public Medicine(String medicineName, String manufacturer, String category, 
                   BigDecimal unitPrice, int stockQuantity, LocalDate expiryDate) {
        this.medicineName = medicineName;
        this.manufacturer = manufacturer;
        this.category = category;
        this.unitPrice = unitPrice;
        this.stockQuantity = stockQuantity;
        this.expiryDate = expiryDate;
    }
    
    // Getters and Setters
    public int getMedicineId() { return medicineId; }
    public void setMedicineId(int medicineId) { this.medicineId = medicineId; }
    
    public String getMedicineName() { return medicineName; }
    public void setMedicineName(String medicineName) { this.medicineName = medicineName; }
    
    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
    
    public int getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }
    
    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }
    
    @Override
    public String toString() {
        return medicineName + " - " + manufacturer + " (Stock: " + stockQuantity + ")";
    }
}