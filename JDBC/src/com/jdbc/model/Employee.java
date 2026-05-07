package com.jdbc.model;

public class Employee {
    private int employeeId;
    private String  employeeName;
    private String employeeAddress;
    private double employeeSalary;

    public Employee(double employeeSalary, String employeeAddress, String employeeName) {
        super();
        this.employeeSalary = employeeSalary;
        this.employeeAddress = employeeAddress;
        this.employeeName = employeeName;
    }

    public Employee(String s, String employeeAddress, double v) {
    }

    public int getEmployeeId() {

        return employeeId;
    }

    public void setEmployeeId(int employeeId) {

        this.employeeId = employeeId;
    }

    public String getEmployeeName() {

        return employeeName;
    }

    public void setEmployeeName(String employeeName) {

        this.employeeName = employeeName;
    }

    public String getEmployeeAddress() {

        return employeeAddress;
    }

    public void setEmployeeAddress(String employeeAddress) {

        this.employeeAddress = employeeAddress;
    }

    public double getEmployeeSalary() {

        return employeeSalary;
    }

    public void setEmployeeSalary(double employeeSalary) {

        this.employeeSalary = employeeSalary;
    }
}