package com.hospital.ui;

import com.hospital.service.HospitalService;
import com.hospital.model.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

public class HospitalManagementSystem {
    private HospitalService hospitalService;
    private Scanner scanner;
    
    public HospitalManagementSystem() {
        this.hospitalService = new HospitalService();
        this.scanner = new Scanner(System.in);
    }
    
    public void start() {
        System.out.println("=== Hospital Management System ===");
        
        while (true) {
            displayMainMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    patientManagement();
                    break;
                case 2:
                    appointmentManagement();
                    break;
                case 3:
                    pharmacyManagement();
                    break;
                case 4:
                    System.out.println("Thank you for using Hospital Management System!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private void displayMainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Patient Management");
        System.out.println("2. Appointment Management");
        System.out.println("3. Pharmacy Management");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private void patientManagement() {
        System.out.println("\n=== Patient Management ===");
        System.out.println("1. Register New Patient");
        System.out.println("2. View Patient Details");
        System.out.println("3. View All Patients");
        System.out.print("Enter your choice: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                registerNewPatient();
                break;
            case 2:
                viewPatientDetails();
                break;
            case 3:
                viewAllPatients();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
    
    private void registerNewPatient() {
        System.out.println("\n=== Register New Patient ===");
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();
        System.out.print("Date of Birth (YYYY-MM-DD): ");
        LocalDate dob = LocalDate.parse(scanner.nextLine());
        System.out.print("Gender (Male/Female/Other): ");
        String gender = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Address: ");
        String address = scanner.nextLine();
        System.out.print("Emergency Contact: ");
        String emergencyContact = scanner.nextLine();
        
        if (hospitalService.registerPatient(firstName, lastName, dob, gender, phone, email, address, emergencyContact)) {
            System.out.println("Patient registered successfully!");
        } else {
            System.out.println("Failed to register patient.");
        }
    }
    
    private void viewPatientDetails() {
        System.out.print("Enter Patient ID: ");
        int patientId = scanner.nextInt();
        Patient patient = hospitalService.findPatient(patientId);
        hospitalService.displayPatientInfo(patient);
    }
    
    private void viewAllPatients() {
        List<Patient> patients = hospitalService.getAllPatients();
        System.out.println("\n=== All Patients ===");
        for (Patient patient : patients) {
            System.out.println(patient);
        }
    }
    
    private void appointmentManagement() {
        System.out.println("\n=== Appointment Management ===");
        System.out.println("1. Schedule Appointment");
        System.out.println("2. View Doctor Appointments");
        System.out.println("3. Complete Appointment");
        System.out.print("Enter your choice: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                scheduleAppointment();
                break;
            case 2:
                viewDoctorAppointments();
                break;
            case 3:
                completeAppointment();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
    
    private void scheduleAppointment() {
        System.out.println("\n=== Schedule Appointment ===");
        System.out.print("Patient ID: ");
        int patientId = scanner.nextInt();
        System.out.print("Doctor ID: ");
        int doctorId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Appointment Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());
        System.out.print("Appointment Time (HH:MM): ");
        LocalTime time = LocalTime.parse(scanner.nextLine());
        
        if (hospitalService.scheduleAppointment(patientId, doctorId, date, time)) {
            System.out.println("Appointment scheduled successfully!");
        } else {
            System.out.println("Failed to schedule appointment.");
        }
    }
    
    private void viewDoctorAppointments() {
        System.out.print("Enter Doctor ID: ");
        int doctorId = scanner.nextInt();
        List<Appointment> appointments = hospitalService.getDoctorAppointments(doctorId);
        
        System.out.println("\n=== Doctor Appointments ===");
        for (Appointment apt : appointments) {
            System.out.printf("ID: %d | Patient: %d | Date: %s | Time: %s | Status: %s%n",
                apt.getAppointmentId(), apt.getPatientId(), apt.getAppointmentDate(),
                apt.getAppointmentTime(), apt.getStatus());
        }
    }
    
    private void completeAppointment() {
        System.out.print("Enter Appointment ID: ");
        int appointmentId = scanner.nextInt();
        
        if (hospitalService.completeAppointment(appointmentId)) {
            System.out.println("Appointment marked as completed!");
        } else {
            System.out.println("Failed to update appointment.");
        }
    }
    
    private void pharmacyManagement() {
        System.out.println("\n=== Pharmacy Management ===");
        System.out.println("1. Add Medicine");
        System.out.println("2. View Inventory");
        System.out.println("3. Update Stock");
        System.out.println("4. Low Stock Alert");
        System.out.print("Enter your choice: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                addMedicine();
                break;
            case 2:
                hospitalService.displayMedicineInventory();
                break;
            case 3:
                updateStock();
                break;
            case 4:
                lowStockAlert();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
    
    private void addMedicine() {
        System.out.println("\n=== Add Medicine ===");
        System.out.print("Medicine Name: ");
        String name = scanner.nextLine();
        System.out.print("Manufacturer: ");
        String manufacturer = scanner.nextLine();
        System.out.print("Category: ");
        String category = scanner.nextLine();
        System.out.print("Unit Price: ");
        BigDecimal price = scanner.nextBigDecimal();
        System.out.print("Stock Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Expiry Date (YYYY-MM-DD): ");
        LocalDate expiryDate = LocalDate.parse(scanner.nextLine());
        
        if (hospitalService.addMedicine(name, manufacturer, category, price, quantity, expiryDate)) {
            System.out.println("Medicine added successfully!");
        } else {
            System.out.println("Failed to add medicine.");
        }
    }
    
    private void updateStock() {
        System.out.print("Enter Medicine ID: ");
        int medicineId = scanner.nextInt();
        System.out.print("New Stock Quantity: ");
        int newQuantity = scanner.nextInt();
        
        if (hospitalService.updateMedicineStock(medicineId, newQuantity)) {
            System.out.println("Stock updated successfully!");
        } else {
            System.out.println("Failed to update stock.");
        }
    }
    
    private void lowStockAlert() {
        System.out.print("Enter threshold quantity: ");
        int threshold = scanner.nextInt();
        List<Medicine> lowStockMedicines = hospitalService.getLowStockAlert(threshold);
        
        System.out.println("\n=== Low Stock Alert ===");
        for (Medicine medicine : lowStockMedicines) {
            System.out.printf("ALERT: %s - Stock: %d%n", medicine.getMedicineName(), medicine.getStockQuantity());
        }
    }
    
    public static void main(String[] args) {
        new HospitalManagementSystem().start();
    }
}