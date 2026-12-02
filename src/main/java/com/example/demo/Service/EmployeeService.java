package com.example.demo.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.DAO.EmployeeDAO;
import com.example.demo.Model.EmployeeEntity;

@Service
public class EmployeeService {
    private final EmployeeDAO dao;

    public EmployeeService(EmployeeDAO dao) {
        this.dao = dao;
    }

    public EmployeeEntity addEmployee(EmployeeEntity employee) {
        if (employee.getSalary() <= 0)
            throw new RuntimeException("Salary must be greater than zero");

        if (employee.getEmail() != null && dao.emailExists(employee.getEmail()))
            throw new RuntimeException("Email already exists");

        return dao.save(employee);
    }

    public List<EmployeeEntity> getAllEmployees() {
        return dao.findAll();
    }

    public EmployeeEntity getEmployee(int id) {
        return dao.findById(id)
            .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    public EmployeeEntity updateEmployee(int id, EmployeeEntity employee) {
        EmployeeEntity old = getEmployee(id);

        if (employee.getSalary() <= 0)
            throw new RuntimeException("Salary must be greater than zero");

        if (employee.getEmail() != null && dao.emailExistsForOther(id, employee.getEmail()))
            throw new RuntimeException("Email already exists");

        old.setEmployeeName(employee.getEmployeeName());
        old.setEmail(employee.getEmail());
        old.setPhoneNumber(employee.getPhoneNumber());
        old.setDesignation(employee.getDesignation());
        old.setDepartment(employee.getDepartment());
        old.setSalary(employee.getSalary());
        old.setJoiningDate(employee.getJoiningDate());
        old.setEmploymentStatus(employee.getEmploymentStatus());

        return dao.save(old);
    }

    public String deleteEmployee(int id) {
        getEmployee(id);
        dao.delete(id);
        return "Employee deleted successfully";
    }

    public List<EmployeeEntity> getByDepartment(String department) {
        return dao.findByDepartment(department);
    }

    public List<EmployeeEntity> getByDesignation(String designation) {
        return dao.findByDesignation(designation);
    }

    public List<EmployeeEntity> getBySalary(double amount) {
        return dao.findBySalary(amount);
    }
}