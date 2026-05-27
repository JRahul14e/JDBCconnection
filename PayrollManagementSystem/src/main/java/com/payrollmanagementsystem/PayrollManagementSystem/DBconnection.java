package com.payrollmanagementsystem.PayrollManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBconnection {

    static String url=
            "jdbc:mysql://localhost:3306/payroll";

    static String username="root";

    static String password="Sahithya0205";

    public static Connection getConnection(){

        try{

            Class.forName(
                    "com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection("jdbc:mysql://localhost:3306/payroll","root","Sahithya0205");
        }

        catch(Exception e){

            System.out.println(e);

        }

        return null;

    }

}