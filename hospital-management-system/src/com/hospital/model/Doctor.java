package com.hospital.model;

import java.time.LocalTime;

public class Doctor {
    private int doctorId;
    private String firstName;
    private String lastName;
    private String specialization;
    private String phone;
    private String email;
    private LocalTime scheduleStart;
    private LocalTime scheduleEnd;
    
    public Doctor() {}
    
    public Doctor(String firstName, String lastName, String specialization, String phone, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.specialization = specialization;
        this.phone = phone;
        this.email = email;
        this.scheduleStart = LocalTime.of(9, 0);
        this.scheduleEnd = LocalTime.of(17, 0);
    }
    
    // Getters and Setters
    public int getDoctorId() { return doctorId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public LocalTime getScheduleStart() { return scheduleStart; }
    public void setScheduleStart(LocalTime scheduleStart) { this.scheduleStart = scheduleStart; }
    
    public LocalTime getScheduleEnd() { return scheduleEnd; }
    public void setScheduleEnd(LocalTime scheduleEnd) { this.scheduleEnd = scheduleEnd; }
    
    @Override
    public String toString() {
        return "Dr. " + firstName + " " + lastName + " (" + specialization + ")";
    }
}