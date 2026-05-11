package com.example.attedancemanagementsystem.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
@Entity
@Table(name="attedance")
public class Attedance {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String employeeName;
    private String employeeId;
    private LocalDate date;
    private String status;
    private Double workingHours;
    public Attedance(){

    }
    public Attedance(Long id,String employeeName, String employeeId, LocalDate date, String status, Double workingHours)
    {
        this.id=id;
        this.employeeName=employeeName;
        this.employeeId=employeeId;
        this.date=date;
        this.status=status;
        this.workingHours=workingHours;
    }
    public Long getId() {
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

    public void setId(Long id) {
        this.id = id;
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
