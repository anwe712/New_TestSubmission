package com.employee.service.impl;

import com.employee.pojo.Employee;
import com.employee.service.EmployeeService;

public class EmployeeServiceImpl implements EmployeeService {

    private Employee employee;

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    @Override
    public void addEmployee() {
        System.out.println("Employee Added");
        employee.displayEmployee();
    }

    @Override
    public void updateEmployee() {
        System.out.println("Employee Updated");
    }

    @Override
    public void deleteEmployee() {
        System.out.println("Employee Deleted");
    }

    @Override
    public void getEmployee() {
        System.out.println("Employee Details:");
        employee.displayEmployee();
    }
}