package com.tka.jdbc_4;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class DatabaseOperation {
    // db config
    private static String driverClass = "com.mysql.cj.jdbc.Driver";
    private static String databaseUrl = "jdbc:mysql://localhost:3306/";
    private static String databaseName = "batch_1345";
    private static String databaseUsername = "root";
    private static String databasePassword = "Mayur@11";
    private static Connection connection = null;
    private static PreparedStatement preparedStatement = null;
    private static ResultSet resultSet = null;

    // open db connection
    private void openConnection() {
        try {
            Class.forName(driverClass);
            connection = DriverManager.getConnection(
                    databaseUrl + databaseName, databaseUsername, databasePassword);
        } catch (ClassNotFoundException e) {
            System.out.println(e);
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // close resources
    private void closeConnection() {
        try {
            if (resultSet != null) {
                resultSet.close();
                resultSet = null;
            }
            if (preparedStatement != null) {
                preparedStatement.close();
                preparedStatement = null;
            }
            if (connection != null) {
                connection.close();
                connection = null;
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // insert
    public void insertEmployee(Employee employee) {
        String query = "insert into employee (id, name, age, city, designation, qualification, salary, email) "
                     + "values (?,?,?,?,?,?,?,?)";
        try {
            openConnection();
            if (connection == null) return;

            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, employee.getId());
            preparedStatement.setString(2, employee.getName());
            preparedStatement.setInt(3, employee.getAge());
            preparedStatement.setString(4, employee.getCity());
            preparedStatement.setString(5, employee.getDesignation());
            preparedStatement.setString(6, employee.getQualification());
            preparedStatement.setDouble(7, employee.getSalary());
            preparedStatement.setString(8, employee.getEmail());

            int row = preparedStatement.executeUpdate();
            if (row > 0)
                System.out.println("Employee Data Inserted...");
            else
                System.out.println("Employee Data Not Inserted...");
        } catch (SQLException e) {
            System.out.println(e);
        } finally {
            closeConnection();
        }
    }

    // get one record
    public void showEmployeeById(int id) {
        String query = "select * from employee where id=?";
        try {
            openConnection();
            if (connection == null) return;

            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, id);
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                Employee emp = new Employee();
                emp.setId(resultSet.getInt("id"));
                emp.setName(resultSet.getString("name"));
                emp.setAge(resultSet.getInt("age"));
                emp.setCity(resultSet.getString("city"));
                emp.setDesignation(resultSet.getString("designation"));
                emp.setQualification(resultSet.getString("qualification"));
                emp.setSalary(resultSet.getDouble("salary"));
                emp.setEmail(resultSet.getString("email"));

                System.out.println("--------------------------------");
                System.out.println("ID            -: " + emp.getId());
                emp.displayDetails();
                System.out.println("Designation   -: " + emp.getDesignation());
                System.out.println("Qualification -: " + emp.getQualification());
                System.out.println("Salary        -: " + emp.getSalary());
            } else {
                System.out.println("Employee Data Not Found...");
            }
        } catch (SQLException e) {
            System.out.println(e);
        } finally {
            closeConnection();
        }
    }

    // get all records
    public void showAllEmployees() {
        String query = "select * from employee";
        try {
            openConnection();
            if (connection == null) return;

            preparedStatement = connection.prepareStatement(query);
            resultSet = preparedStatement.executeQuery();

            boolean found = false;
            while (resultSet.next()) {
                found = true;
                Employee emp = new Employee();
                emp.setId(resultSet.getInt("id"));
                emp.setName(resultSet.getString("name"));
                emp.setAge(resultSet.getInt("age"));
                emp.setCity(resultSet.getString("city"));
                emp.setDesignation(resultSet.getString("designation"));
                emp.setQualification(resultSet.getString("qualification"));
                emp.setSalary(resultSet.getDouble("salary"));
                emp.setEmail(resultSet.getString("email"));

                System.out.println("--------------------------------");
                System.out.println("ID            -: " + emp.getId());
                emp.displayDetails();
                System.out.println("Designation   -: " + emp.getDesignation());
                System.out.println("Qualification -: " + emp.getQualification());
                System.out.println("Salary        -: " + emp.getSalary());
            }
            if (!found) {
                System.out.println("No Employee Data Found...");
            }
        } catch (SQLException e) {
            System.out.println(e);
        } finally {
            closeConnection();
        }
    }

    // update
    public void updateEmployee(Employee employee) {
        String query = "update employee set name=?, age=?, city=?, designation=?, "
                     + "qualification=?, salary=?, email=? where id=?";
        try {
            openConnection();
            if (connection == null) return;

            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, employee.getName());
            preparedStatement.setInt(2, employee.getAge());
            preparedStatement.setString(3, employee.getCity());
            preparedStatement.setString(4, employee.getDesignation());
            preparedStatement.setString(5, employee.getQualification());
            preparedStatement.setDouble(6, employee.getSalary());
            preparedStatement.setString(7, employee.getEmail());
            preparedStatement.setInt(8, employee.getId());

            int row = preparedStatement.executeUpdate();
            if (row > 0)
                System.out.println("Employee Data Updated...");
            else
                System.out.println("Employee Data Not Updated (ID not found)...");
        } catch (SQLException e) {
            System.out.println(e);
        } finally {
            closeConnection();
        }
    }

    // delete
    public void deleteEmployee(int id) {
        String query = "delete from employee where id=?";
        try {
            openConnection();
            if (connection == null) return;

            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, id);

            int row = preparedStatement.executeUpdate();
            if (row > 0)
                System.out.println("Employee Data Deleted...");
            else
                System.out.println("Employee Data Not Deleted (ID not found)...");
        } catch (SQLException e) {
            System.out.println(e);
        } finally {
            closeConnection();
        }
    }

    // safe int input
    private int readIntInput(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid whole number.");
            }
        }
    }

    // menu
    public void showMenu() {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Employee Menu ---");
            System.out.println("1. Insert Employee");
            System.out.println("2. Show Employee By ID");
            System.out.println("3. Show All Employees");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            choice = readIntInput(sc, "Enter your choice: ");

            switch (choice) {
                case 1:
                    Employee emp = new Employee();
                    emp.acceptEmployeeData();
                    insertEmployee(emp);
                    break;
                case 2:
                    showEmployeeById(readIntInput(sc, "Enter Employee ID: "));
                    break;
                case 3:
                    showAllEmployees();
                    break;
                case 4:
                    System.out.println("Enter existing ID and new details:");
                    Employee updated = new Employee();
                    updated.acceptEmployeeData();
                    updateEmployee(updated);
                    break;
                case 5:
                    deleteEmployee(readIntInput(sc, "Enter Employee ID: "));
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Enter 1 to 6.");
            }
        } while (choice != 6);

        sc.close();
    }
}