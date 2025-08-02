package com.cts.EmployeeInfo.repository;

import com.cts.EmployeeInfo.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer> {

    Optional<Employee> findByEmpId(String empId);

    Optional<Employee> findByPhoneNumber(String phoneNumber);

    Optional<Employee> findByEmail(String email);
}
