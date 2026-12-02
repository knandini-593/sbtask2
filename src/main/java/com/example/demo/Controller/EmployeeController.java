package com.example.demo.Controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import com.example.demo.Model.EmployeeEntity;
import com.example.demo.Service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> addEmployee(@RequestBody EmployeeEntity employee) {
        try {
            return ResponseEntity.ok(service.addEmployee(employee));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<EmployeeEntity> getAllEmployees() {
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getEmployee(@PathVariable int id) {
        try {
            return ResponseEntity.ok(service.getEmployee(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable int id,
            @RequestBody EmployeeEntity employee) {
        try {
            return ResponseEntity.ok(service.updateEmployee(id, employee));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable int id) {
        try {
            return ResponseEntity.ok(service.deleteEmployee(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    @GetMapping("/department/{department}")
    public List<EmployeeEntity> getByDepartment(@PathVariable String department) {
        return service.getByDepartment(department);
    }

    @GetMapping("/designation/{designation}")
    public List<EmployeeEntity> getByDesignation(@PathVariable String designation) {
        return service.getByDesignation(designation);
    }

    @GetMapping("/salary/above/{amount}")
    public List<EmployeeEntity> getBySalary(@PathVariable double amount) {
        return service.getBySalary(amount);
    }
}