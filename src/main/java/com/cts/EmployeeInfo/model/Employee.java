package com.cts.EmployeeInfo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "emp")
public class Employee {
    @Id
    public int id;
    public String empId;
    public String empName;
    public String email;
    public String phoneNumber;
    public String location;
    public String managerName;
    public String hrName;
    public double salary;

    public Employee() {
        // Default constructor required by JPA
    }

//    public Employee(int id, String empId, String empName, String email, String phoneNumber, String location, String managerName, String hrName, double salary) {
//        this.id = id;
//        this.empId = empId;
//        this.empName = empName;
//        this.email = email;
//        this.phoneNumber = phoneNumber;
//        this.location = location;
//        this.managerName = managerName;
//        this.hrName = hrName;
//        this.salary = salary;
//    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    public String getHrName() {
        return hrName;
    }

    public void setHrName(String hrName) {
        this.hrName = hrName;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

}
