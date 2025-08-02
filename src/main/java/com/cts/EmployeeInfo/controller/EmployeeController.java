package com.cts.EmployeeInfo.controller;

import com.cts.EmployeeInfo.model.Employee;
import com.cts.EmployeeInfo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/cts")
public class EmployeeController {
    @Autowired
    private EmployeeService service;

    @PostMapping
    public Employee createEmployee(@RequestBody Employee emp) {
        return service.create(emp);
    }

    @GetMapping
    public List<Employee> getAllEmployee() {
        return service.getAllEmployee();
    }

    @GetMapping("/id/{empId}")
    public Employee getByEmpId(@PathVariable String empId) {
        return service.getByEmpId(empId);
    }

    @GetMapping("/phone/{phoneNumber}")
    public Employee getByPhoneNumber(@PathVariable String phoneNumber) {
        return service.getByPhoneNumber(phoneNumber);
    }

    @GetMapping("/email/{email}")
    public Employee getByEmail(@PathVariable String email) {
        return service.getByEmail(email);
    }

    @PutMapping("/{empId}")
    public Employee updateByEmpId(@PathVariable String empId,@RequestBody Employee emp) {
        return service.updateByEmpId(empId, emp);
    }

    @DeleteMapping("/{empId}")
    public void deleteByEmpId(@PathVariable String empId) {
        service.deleteByEmpId(empId);
    }
}
