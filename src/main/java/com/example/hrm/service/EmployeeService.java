package com.example.hrm.service;

import com.example.hrm.dto.*;
import com.example.hrm.exception.ResourceNotFoundException;
import com.example.hrm.model.Employee;
import com.example.hrm.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class EmployeeService {

    // Внедрение зависимости через конструктор (best practice)
    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public EmployeeResponseDto create(EmployeeRequestDto dto) {
        Employee emp = mapToEntity(dto);
        return mapToResponse(repository.save(emp));
    }

    @Transactional(readOnly = true) // Оптимизация: транзакция только для чтения
    public List<EmployeeResponseDto> findAll() {
        return repository.findAll().stream().map(this::mapToResponse).toList();
    }

    @Transactional(readOnly = true)
    public EmployeeResponseDto findById(Long id) {
        return mapToResponse(repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Сотрудник не найден: " + id)));
    }

    public void delete(Long id) {
        if (!repository.existsById(id))
            throw new ResourceNotFoundException("Сотрудник не найден: " + id);
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<EmployeeResponseDto> findByPosition(String position) {
        return repository.findByPosition(position).stream().map(this::mapToResponse).toList();
    }

    @Transactional(readOnly = true)
    public EmployeeStatsDto getStats() {
        List<Employee> all = repository.findAll();
        if (all.isEmpty()) return new EmployeeStatsDto(0L, BigDecimal.ZERO, null);

        // Расчет средней зарплаты с округлением до 2 знаков
        BigDecimal avg = all.stream()
                .map(Employee::getSalary)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(BigDecimal.valueOf(all.size()), 2, BigDecimal.ROUND_HALF_UP);

        Employee top = repository.findTopByOrderBySalaryDesc();
        return new EmployeeStatsDto((long)all.size(), avg, mapToResponse(top));
    }

    // Преобразование DTO -> Entity
    private Employee mapToEntity(EmployeeRequestDto dto) {
        Employee emp = new Employee();
        emp.setName(dto.getName());
        emp.setPosition(dto.getPosition());
        emp.setSalary(dto.getSalary());
        emp.setHireDate(dto.getHireDate());
        return emp;
    }

    // Преобразование Entity -> DTO
    private EmployeeResponseDto mapToResponse(Employee emp) {
        EmployeeResponseDto dto = new EmployeeResponseDto();
        dto.setId(emp.getId());
        dto.setName(emp.getName());
        dto.setPosition(emp.getPosition());
        dto.setSalary(emp.getSalary());
        dto.setHireDate(emp.getHireDate());
        return dto;
    }
}