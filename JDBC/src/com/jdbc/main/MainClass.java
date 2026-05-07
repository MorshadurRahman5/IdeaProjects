package com.jdbc.main;

import com.jdbc.model.Employee;
import com.jdbc.service.DatabaseService;

import java.sql.SQLException;
import java.util.Scanner;

public class MainClass {
    public static void main(String[] args){

        DatabaseService databaseService = new DatabaseService();

        try(Scanner scanner = new Scanner(System.in);) {

            boolean isRunning = true;

            while(isRunning){
                System.out.println("Enter choice");
                System.out.println("1. Insert");
                System.out.println("2. Select all");
                System.out.println("3. Select employee by an Id");
                System.out.println("4. Delete employee");
                System.out.println("5. Update employee");
                System.out.println("6. Exit");

                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice){
                    case 1:
                        System.out.println("Enter name, address, salary");
                        databaseService.insertEmployee(new Employee(scanner.nextLine(),
                                scanner.nextLine(), Double.parseDouble(scanner.nextLine())));
                        break;
                    case 2:
                        System.out.println(choice);
                        break;
                    case 3:
                        System.out.println(choice);
                        break;
                    case 4:
                        System.out.println(choice);
                        break;
                    case 5:
                        System.out.println(choice);
                        break;
                    case 6:
                        System.out.println("Thank you. Visit again.");
                        isRunning = false;
                        break;
                    default:
                        System.out.println("Incorrect choice");
                        break;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Something went wrong" +e);
        }
    }

}
