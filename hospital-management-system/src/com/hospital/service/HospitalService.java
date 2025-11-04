package com.hospital.service;

import com.hospital.dao.*;
import com.hospital.model.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class HospitalService {
    private PatientDAO patientDAO;
    private AppointmentDAO appointmentDAO;
    private PharmacyDAO pharmacyDAO;
    
    public HospitalService() {
        this.patientDAO = new PatientDAO();
        this.appointmentDAO = new AppointmentDAO();
        this.pharmacyDAO = new PharmacyDAO();
    }
    
    // Patient Services
    public boolean registerPatient(String firstName, String lastName, LocalDate dateOfBirth, 
                                 String gender, String phone, String email, String address, String emergencyContact) {
        Patient patient = new Patient(firstName, lastName, dateOfBirth, gender, phone, email, address, emergencyContact);
        return patientDAO.addPatient(patient);
    }
    
    public Patient findPatient(int patientId) {
        return patientDAO.getPatientById(patientId);
    }
    
    public List<Patient> getAllPatients() {
        return patientDAO.getAllPatients();
    }
    
    // Appointment Services
    public boolean scheduleAppointment(int patientId, int doctorId, LocalDate date, LocalTime time) {
        Appointment appointment = new Appointment(patientId, doctorId, date, time);
        return appointmentDAO.scheduleAppointment(appointment);
    }
    
    public List<Appointment> getDoctorAppointments(int doctorId) {
        return appointmentDAO.getAppointmentsByDoctor(doctorId);
    }
    
    public List<Appointment> getPatientAppointments(int patientId) {
        return appointmentDAO.getAppointmentsByPatient(patientId);
    }
    
    public boolean completeAppointment(int appointmentId) {
        return appointmentDAO.updateAppointmentStatus(appointmentId, "Completed");
    }
    
    public boolean cancelAppointment(int appointmentId) {
        return appointmentDAO.updateAppointmentStatus(appointmentId, "Cancelled");
    }
    
    // Pharmacy Services
    public boolean addMedicine(String name, String manufacturer, String category, 
                             BigDecimal price, int quantity, LocalDate expiryDate) {
        Medicine medicine = new Medicine(name, manufacturer, category, price, quantity, expiryDate);
        return pharmacyDAO.addMedicine(medicine);
    }
    
    public List<Medicine> getAllMedicines() {
        return pharmacyDAO.getAllMedicines();
    }
    
    public List<Medicine> getLowStockAlert(int threshold) {
        return pharmacyDAO.getLowStockMedicines(threshold);
    }
    
    public boolean updateMedicineStock(int medicineId, int newQuantity) {
        return pharmacyDAO.updateStock(medicineId, newQuantity);
    }
    
    public Medicine findMedicine(int medicineId) {
        return pharmacyDAO.getMedicineById(medicineId);
    }
    
    // Utility Methods
    public void displayPatientInfo(Patient patient) {
        if (patient != null) {
            System.out.println("=== Patient Information ===");
            System.out.println("ID: " + patient.getPatientId());
            System.out.println("Name: " + patient.getFirstName() + " " + patient.getLastName());
            System.out.println("DOB: " + patient.getDateOfBirth());
            System.out.println("Gender: " + patient.getGender());
            System.out.println("Phone: " + patient.getPhone());
            System.out.println("Email: " + patient.getEmail());
            System.out.println("Address: " + patient.getAddress());
            System.out.println("Emergency Contact: " + patient.getEmergencyContact());
        }
    }
    
    public void displayMedicineInventory() {
        List<Medicine> medicines = getAllMedicines();
        System.out.println("=== Pharmacy Inventory ===");
        for (Medicine medicine : medicines) {
            System.out.printf("ID: %d | %s | %s | Stock: %d | Price: $%.2f | Expiry: %s%n",
                medicine.getMedicineId(), medicine.getMedicineName(), medicine.getManufacturer(),
                medicine.getStockQuantity(), medicine.getUnitPrice(), medicine.getExpiryDate());
        }
    }
}