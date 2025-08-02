package com.cts.EmployeeInfo.service;

import com.cts.EmployeeInfo.model.Employee;
import com.cts.EmployeeInfo.repository.EmployeeRepo;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepo repo;
    public Employee create(Employee emp) {
        return repo.save(emp);
    }

    public List<Employee> getAllEmployee() {
        return repo.findAll();
    }

    public Employee getByEmpId(String empId) {
        return repo.findByEmpId(empId).orElseThrow(()->new EntityNotFoundException("Employee not found with empId: "+empId));
    }

    public Employee getByPhoneNumber(String phoneNumber) {
        return repo.findByPhoneNumber(phoneNumber).orElseThrow(() -> new EntityNotFoundException("Employee not found with phoneNumber:"+phoneNumber));
    }

    public Employee getByEmail(String email) {
        return repo.findByEmail(email).orElseThrow(() -> new EntityNotFoundException("Employee not found with email:"+email));
    }

    public Employee updateByEmpId(String empId, Employee emp) {
        Employee existingEmployee = getByEmpId(empId);
        existingEmployee.setEmail(emp.getEmail());
        existingEmployee.setPhoneNumber(emp.getPhoneNumber());
        existingEmployee.setLocation(emp.getLocation());
        existingEmployee.setManagerName(emp.getManagerName());
        existingEmployee.setHrName(emp.getHrName());
        existingEmployee.setSalary(emp.getSalary());
        return repo.save(existingEmployee);
    }

    public void deleteByEmpId(String empId) {
        Employee existingEmployee = getByEmpId(empId);
        repo.delete(existingEmployee);
    }
}
