package com.examly.springapp.model;

import java.time.LocalDateTime;
import jakarta.persistence.*;

@Entity
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;
    
    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;
    
    private LocalDateTime appointmentTime;
    private String status;
    private String notes;
    
    public Appointment() {
    }
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Long getAppointmentId() {
        return id;
    }
    public void setAppointmentId(Long id) {
        this.id = id;
    }
    public Patient getPatient() {
        return patient;
    }
    public void setPatient(Patient patient) {
        this.patient = patient;
    }
    public Doctor getDoctor() {
        return doctor;
    }
    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }
    public Long getPatientId() {
        return patient != null ? patient.getId() : null;
    }
    public void setPatientId(Long patientId) {
        if (patient == null) {
            patient = new Patient();
        }
        patient.setId(patientId);
    }
    public Long getDoctorId() {
        return doctor != null ? doctor.getId() : null;
    }
    public void setDoctorId(Long doctorId) {
        if (doctor == null) {
            doctor = new Doctor();
        }
        doctor.setId(doctorId);
    }
    public LocalDateTime getAppointmentTime() {
        return appointmentTime;
    }
    public void setAppointmentTime(LocalDateTime appointmentTime) {
        this.appointmentTime = appointmentTime;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getNotes() {
        return notes;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }
}
