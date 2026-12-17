package com.tka.jdbc_4;

import java.util.Scanner;

import lombok.Data;

@Data
public class Employee extends Person {
    private int id;
    private String designation;
    private String qualification;
    private double salary;

    private static Scanner scanner = new Scanner(System.in);

    // take input from user
    public void acceptEmployeeData() {
        System.out.print("Enter Employee ID: ");
        this.setId(Integer.parseInt(scanner.nextLine().trim()));

        System.out.print("Enter Employee Name: ");
        this.setName(scanner.nextLine().trim());

        System.out.print("Enter Employee Age: ");
        this.setAge(Integer.parseInt(scanner.nextLine().trim()));

        System.out.print("Enter Employee City: ");
        this.setCity(scanner.nextLine().trim());

        System.out.print("Enter Employee Designation: ");
        this.setDesignation(scanner.nextLine().trim());

        System.out.print("Enter Employee Qualification: ");
        this.setQualification(scanner.nextLine().trim());

        System.out.print("Enter Employee Salary: ");
        this.setSalary(Double.parseDouble(scanner.nextLine().trim()));

        System.out.print("Enter Employee Email: ");
        this.setEmail(scanner.nextLine().trim());
    }
}