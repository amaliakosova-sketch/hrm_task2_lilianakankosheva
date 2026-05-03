package com.example.hrm.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

// DTO для создания сотрудника (без ID)
public class EmployeeRequestDto {

    @NotBlank
    private String name;

    @NotBlank
    private String position;

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal salary;

    @NotNull
    private LocalDate hireDate;

    // Конструктор по умолчанию
    public EmployeeRequestDto() {}

    // Конструктор с параметрами
    public EmployeeRequestDto(String name, String position, BigDecimal salary, LocalDate hireDate) {
        this.name = name;
        this.position = position;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public BigDecimal getSalary() { return salary; }
    public void setSalary(BigDecimal salary) { this.salary = salary; }
    public LocalDate getHireDate() { return hireDate; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }
}