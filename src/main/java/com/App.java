package com;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context= new AnnotationConfigApplicationContext(DataBaseConnections.class);
		/*
		 * DataBaseConnections bean = context.getBean(DataBaseConnections.class);
		 * 
		 * System.out.println(bean);
		 */
        EmployeeDataBaseOperations empDB = context.getBean(EmployeeDataBaseOperations.class);
        Scanner sc = new Scanner(System.in);
        
        while (true) {

            System.out.println("\n===== EMPLOYEE DATABASE MENU =====");
            System.out.println("1. Insert Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Get Employee By ID");
            System.out.println("4. Update Salary By Dept Number");
            System.out.println("5. Delete Employee By ID");
            System.out.println("6. Exit");

            System.out.println("Enter your choice:");
            int choice = sc.nextInt();

            switch (choice) {

            case 1:
                empDB.insertEmployeeDetails();
                break;

            case 2:
                empDB.print();
                break;

            case 3:
                empDB.getEmployeeByUsingId();
                break;

            case 4:
                empDB.upDateSalaryByDeptno();
                break;

            case 5:
                empDB.deleteDetailsByUsingId();
                break;

            case 6:
                System.out.println("Exiting Program...");
                return;

            default:
                System.out.println("Invalid Choice!");
            }
    }}
}
