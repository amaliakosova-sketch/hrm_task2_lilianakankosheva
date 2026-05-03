package com.example.hrm.repository;

import com.example.hrm.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import java.util.List;

// Spring Data JPA автоматически реализует методы по сигнатуре
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByPosition(String position);
    List<Employee> findBySalaryGreaterThanEqual(BigDecimal salary);
    Employee findTopByOrderBySalaryDesc();
}