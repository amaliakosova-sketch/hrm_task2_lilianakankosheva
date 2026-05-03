package com.example.hrm.controller;

import com.example.hrm.dto.*;
import com.example.hrm.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

// REST-контроллер с базовым маршрутом /api/employees
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EmployeeResponseDto> create(@Valid @RequestBody EmployeeRequestDto dto) {
        EmployeeResponseDto created = service.create(dto);
        // Возврат 201 Created с заголовком Location
        return ResponseEntity.created(URI.create("/api/employees/" + created.getId())).body(created);
    }

    @GetMapping
    public List<EmployeeResponseDto> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public EmployeeResponseDto getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/position/{position}")
    public List<EmployeeResponseDto> getByPosition(@PathVariable String position) {
        return service.findByPosition(position);
    }

    @GetMapping("/stats")
    public EmployeeStatsDto getStats() {
        return service.getStats();
    }
}