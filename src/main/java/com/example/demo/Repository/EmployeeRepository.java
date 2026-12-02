package com.example.demo.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Model.EmployeeEntity;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Integer> {
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, int id);
    List<EmployeeEntity> findByDepartmentIgnoreCase(String department);
    List<EmployeeEntity> findByDesignationIgnoreCase(String designation);
    List<EmployeeEntity> findBySalaryGreaterThan(double amount);
}