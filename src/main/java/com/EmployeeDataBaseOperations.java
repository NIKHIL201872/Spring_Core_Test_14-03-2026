package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class EmployeeDataBaseOperations {

    @Autowired
    DataBaseConnections dBC;

    @Autowired
    Scanner sc;

    Connection c1;

    
    public void initConnection() {
        c1 = dBC.mysqlDbConnections();
    }

    
    public void insertEmployeeDetails() {

        initConnection();

        System.out.println("Enter number of insertions");
        int c = sc.nextInt();

        try {

            for (int i = 0; i < c; i++) {

                System.out.println("Enter emp name");
                String name = sc.next();

                System.out.println("Enter dept number");
                int dp = sc.nextInt();

                System.out.println("Enter salary");
                double sal = sc.nextDouble();

                String insert = "insert into employeedb.employee_details (name, salary, dept_number) values (?,?,?)";

                PreparedStatement ps = c1.prepareStatement(insert);

                ps.setString(1, name);
                ps.setDouble(2, sal);
                ps.setInt(3, dp);

                int res = ps.executeUpdate();

                if (res != 0)
                    System.out.println("Data inserted successfully");
                else
                    System.out.println("Not inserted");

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public void print() {

        initConnection();

        try {

            String query = "select * from employee_details";

            PreparedStatement ps = c1.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("Employee Name: " + rs.getString("name")
                        + " Employee Id: " + rs.getInt("id")
                        + " Salary: " + rs.getDouble("salary")
                        + " Dept Number: " + rs.getInt("dept_number"));

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public void getEmployeeByUsingId() {

        initConnection();

        String query = "select * from employee_details where id=?";

        System.out.println("Enter id");
        int id = sc.nextInt();

        try {

            PreparedStatement ps = c1.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("Employee Name: " + rs.getString("name")
                        + " Employee Id: " + rs.getInt("id")
                        + " Salary: " + rs.getDouble("salary")
                        + " Dept Number: " + rs.getInt("dept_number"));

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public void upDateSalaryByDeptno() {

        initConnection();

        String query = "update employee_details set salary=? where dept_number=?";

        System.out.println("Enter new salary");
        double s = sc.nextDouble();

        System.out.println("Enter dept_number");
        int dp = sc.nextInt();

        try {

            PreparedStatement ps = c1.prepareStatement(query);

            ps.setDouble(1, s);
            ps.setInt(2, dp);

            int res = ps.executeUpdate();

            if (res != 0)
                System.out.println("Salary updated successfully");
            else
                System.out.println("No records found");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public void deleteDetailsByUsingId() {

        initConnection();

        String query = "delete from employee_details where id=?";

        System.out.println("Enter id");
        int id = sc.nextInt();

        try {

            PreparedStatement ps = c1.prepareStatement(query);

            ps.setInt(1, id);

            int res = ps.executeUpdate();

            if (res != 0)
                System.out.println("Employee deleted successfully");
            else
                System.out.println("Employee not found");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}