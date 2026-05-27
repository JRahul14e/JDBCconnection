package com.payrollmanagementsystem.PayrollManagementSystem;

import java.util.Scanner;

public class Main {

public static void main(String[] args){

Scanner sc=
new Scanner(System.in);

EmployeeDao dao=
new EmployeeDao();

while(true){

System.out.println("\n------Payroll Menu------");

System.out.println("1.Add Employee");

System.out.println("2.Display Employees");

System.out.println("3.Update Bonus");

System.out.println("4.Delete Employee");

System.out.println("5.Exit");

System.out.print("Enter Choice:");

int ch=sc.nextInt();

switch(ch){

case 1:

System.out.print(
"Employee ID:");

int id=sc.nextInt();

sc.nextLine();

System.out.print(
"Name:");

String name=
sc.nextLine();

System.out.print(
"Department:");

String dept=
sc.nextLine();

System.out.print(
"Basic Salary:");

double salary=
sc.nextDouble();

System.out.print(
"Bonus:");

double bonus=
sc.nextDouble();

System.out.print(
"Tax:");

double tax=
sc.nextDouble();

employee e=
new employee(
id,
name,
dept,
salary,
bonus,
tax);

dao.addEmployee(e);

break;


case 2:

dao.displayEmployees();

break;


case 3:

System.out.print(
"Employee ID:");

id=sc.nextInt();

System.out.print(
"New Bonus:");

bonus=sc.nextDouble();

dao.updateBonus(
id,
bonus);

break;


case 4:

System.out.print(
"Employee ID:");

id=sc.nextInt();

dao.deleteEmployee(id);

break;


case 5:

System.exit(0);

}

}

}

}
