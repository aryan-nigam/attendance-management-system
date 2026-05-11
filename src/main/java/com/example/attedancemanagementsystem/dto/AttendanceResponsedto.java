package com.example.attedancemanagementsystem.dto;

import java.time.LocalDate;

public class AttendanceResponsedto {
    private Long id;
    private String employeeName;
    private String employeeId;
    private LocalDate date;
    private String status;
    private Double workingHours;

    private Long getId(){
        return id;
    }
    public String getEmployeeName() {
        return employeeName;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public Double getWorkingHours() {
        return workingHours;
    }
    public void setId(Long id){
        this.id=id;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setWorkingHours(Double workingHours) {
        this.workingHours = workingHours;
    }
}
