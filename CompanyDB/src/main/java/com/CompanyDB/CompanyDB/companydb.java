package com.CompanyDB.CompanyDB;

import java.sql.*;
import java.util.Scanner;

public class companydb {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/CompanyDB",
                    "root",
                    "Sahithya0205");

            Statement stm = con.createStatement();

            int choice;

            do {

                System.out.println("\n===== Employee Management =====");
                System.out.println("1.Insert Employee");
                System.out.println("2.Display Employees");
                System.out.println("3.Update Salary");
                System.out.println("4.Delete Employee");
                System.out.println("5.Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch(choice) {

                case 1:

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    int result = stm.executeUpdate(
                            "insert into Employee values("
                            + id + ",'"
                            + name + "','"
                            + dept + "',"
                            + salary + ")");

                    if(result>0)
                        System.out.println("Employee Inserted");
                    else
                        System.out.println("Insertion Failed");

                    break;

                case 2:

                    ResultSet rs =
                            stm.executeQuery("select * from Employee");

                    System.out.println("\nEmployee Details");

                    while(rs.next()) {

                        System.out.println(
                                rs.getInt(1)+"   "
                                + rs.getString(2)+"   "
                                + rs.getString(3)+"   "
                                + rs.getDouble(4));
                    }

                    break;

                case 3:

                    System.out.print("Enter Employee ID: ");
                    int empid = sc.nextInt();

                    System.out.print("Enter New Salary: ");
                    double newsalary = sc.nextDouble();

                    result = stm.executeUpdate(
                            "update Employee set salary="
                            + newsalary
                            + " where emp_id="
                            + empid);

                    if(result>0)
                        System.out.println("Salary Updated");
                    else
                        System.out.println("Employee Not Found");

                    break;

                case 4:

                    System.out.print("Enter Employee ID: ");
                    empid = sc.nextInt();

                    result = stm.executeUpdate(
                            "delete from Employee where emp_id="
                            + empid);

                    if(result>0)
                        System.out.println("Employee Deleted");
                    else
                        System.out.println("Employee Not Found");

                    break;

                case 5:

                    System.out.println("Program Closed");
                    break;

                default:
                    System.out.println("Invalid Choice");
                }

            } while(choice!=5);

            con.close();

        }

        catch(Exception e) {
            e.printStackTrace();
        }
    }
}