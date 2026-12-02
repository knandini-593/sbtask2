package com.example.demo.DAO;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;
import com.example.demo.Model.EmployeeEntity;
import com.example.demo.Repository.EmployeeRepository;

@Component
public class EmployeeDAO {
    private final EmployeeRepository repository;

    public EmployeeDAO(EmployeeRepository repository) {
        this.repository = repository;
    }

    public EmployeeEntity save(EmployeeEntity employee) {
        return repository.save(employee);
    }

    public List<EmployeeEntity> findAll() {
        return repository.findAll();
    }

    public Optional<EmployeeEntity> findById(int id) {
        return repository.findById(id);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }

    public boolean emailExists(String email) {
        return repository.existsByEmail(email);
    }

    public boolean emailExistsForOther(int id, String email) {
        return repository.existsByEmailAndIdNot(email, id);
    }

    public List<EmployeeEntity> findByDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }

    public List<EmployeeEntity> findByDesignation(String designation) {
        return repository.findByDesignationIgnoreCase(designation);
    }

    public List<EmployeeEntity> findBySalary(double amount) {
        return repository.findBySalaryGreaterThan(amount);
    }
}