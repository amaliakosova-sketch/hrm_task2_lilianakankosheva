package com.example.hrm.dto;

import java.math.BigDecimal;

// DTO для агрегированной статистики
public class EmployeeStatsDto {

    private Long totalEmployees;
    private BigDecimal averageSalary;
    private EmployeeResponseDto topEarner;

    public EmployeeStatsDto() {}

    public EmployeeStatsDto(Long totalEmployees, BigDecimal averageSalary, EmployeeResponseDto topEarner) {
        this.totalEmployees = totalEmployees;
        this.averageSalary = averageSalary;
        this.topEarner = topEarner;
    }

    public Long getTotalEmployees() { return totalEmployees; }
    public void setTotalEmployees(Long totalEmployees) { this.totalEmployees = totalEmployees; }
    public BigDecimal getAverageSalary() { return averageSalary; }
    public void setAverageSalary(BigDecimal averageSalary) { this.averageSalary = averageSalary; }
    public EmployeeResponseDto getTopEarner() { return topEarner; }
    public void setTopEarner(EmployeeResponseDto topEarner) { this.topEarner = topEarner; }
}