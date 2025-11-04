package com.hospital.dao;

import com.hospital.model.Medicine;
import com.hospital.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PharmacyDAO {
    
    public boolean addMedicine(Medicine medicine) {
        String sql = "INSERT INTO pharmacy_inventory (medicine_name, manufacturer, category, unit_price, stock_quantity, expiry_date) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, medicine.getMedicineName());
            stmt.setString(2, medicine.getManufacturer());
            stmt.setString(3, medicine.getCategory());
            stmt.setBigDecimal(4, medicine.getUnitPrice());
            stmt.setInt(5, medicine.getStockQuantity());
            stmt.setDate(6, Date.valueOf(medicine.getExpiryDate()));
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error adding medicine: " + e.getMessage());
            return false;
        }
    }
    
    public List<Medicine> getAllMedicines() {
        List<Medicine> medicines = new ArrayList<>();
        String sql = "SELECT * FROM pharmacy_inventory ORDER BY medicine_name";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Medicine medicine = new Medicine();
                medicine.setMedicineId(rs.getInt("medicine_id"));
                medicine.setMedicineName(rs.getString("medicine_name"));
                medicine.setManufacturer(rs.getString("manufacturer"));
                medicine.setCategory(rs.getString("category"));
                medicine.setUnitPrice(rs.getBigDecimal("unit_price"));
                medicine.setStockQuantity(rs.getInt("stock_quantity"));
                medicine.setExpiryDate(rs.getDate("expiry_date").toLocalDate());
                medicines.add(medicine);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving medicines: " + e.getMessage());
        }
        return medicines;
    }
    
    public List<Medicine> getLowStockMedicines(int threshold) {
        List<Medicine> medicines = new ArrayList<>();
        String sql = "SELECT * FROM pharmacy_inventory WHERE stock_quantity <= ? ORDER BY stock_quantity";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, threshold);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Medicine medicine = new Medicine();
                medicine.setMedicineId(rs.getInt("medicine_id"));
                medicine.setMedicineName(rs.getString("medicine_name"));
                medicine.setManufacturer(rs.getString("manufacturer"));
                medicine.setCategory(rs.getString("category"));
                medicine.setUnitPrice(rs.getBigDecimal("unit_price"));
                medicine.setStockQuantity(rs.getInt("stock_quantity"));
                medicine.setExpiryDate(rs.getDate("expiry_date").toLocalDate());
                medicines.add(medicine);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving low stock medicines: " + e.getMessage());
        }
        return medicines;
    }
    
    public boolean updateStock(int medicineId, int newQuantity) {
        String sql = "UPDATE pharmacy_inventory SET stock_quantity = ? WHERE medicine_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, newQuantity);
            stmt.setInt(2, medicineId);
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating stock: " + e.getMessage());
            return false;
        }
    }
    
    public Medicine getMedicineById(int medicineId) {
        String sql = "SELECT * FROM pharmacy_inventory WHERE medicine_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, medicineId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Medicine medicine = new Medicine();
                medicine.setMedicineId(rs.getInt("medicine_id"));
                medicine.setMedicineName(rs.getString("medicine_name"));
                medicine.setManufacturer(rs.getString("manufacturer"));
                medicine.setCategory(rs.getString("category"));
                medicine.setUnitPrice(rs.getBigDecimal("unit_price"));
                medicine.setStockQuantity(rs.getInt("stock_quantity"));
                medicine.setExpiryDate(rs.getDate("expiry_date").toLocalDate());
                return medicine;
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving medicine: " + e.getMessage());
        }
        return null;
    }
}