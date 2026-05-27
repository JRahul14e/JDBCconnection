package com.payrollmanagementsystem.PayrollManagementSystem;

import java.sql.*;
import java.util.ArrayList;

public class EmployeeDao{

ArrayList<employee> report=
        new ArrayList<>();


public void addEmployee(employee e){

try{

Connection con=
        DBconnection.getConnection();

double netSalary=
PayrollService.calculateNetSalary(
e.getbasicSalary(),
e.getbonus(),
e.gettax());

e.setnetSalary(netSalary);

String query=
"insert into employee(emp_id,emp_name,department,basic_salary,bonus,tax) values(?,?,?,?,?,?,?)";

PreparedStatement ps=
con.prepareStatement(query);

ps.setInt(1,e.getempId());
ps.setString(2,e.getempName());
ps.setString(3,e.getdepartment());
ps.setDouble(4,e.getbasicSalary());
ps.setDouble(5,e.getbonus());
ps.setDouble(6,e.gettax());
ps.setDouble(7,e.getnetSalary()
		);

ps.executeUpdate();

System.out.println(
"Employee Added");

con.close();

}

catch(Exception ex){

System.out.println(ex);

}

}



public void displayEmployees(){

try{

Connection con=
DBconnection.getConnection();

String sql=
"select * from employee";

PreparedStatement pst=
con.prepareStatement(sql);

ResultSet rs=
pst.executeQuery();

System.out.println(
"\nID\tName\tDepartment\tNetSalary");

while(rs.next()){

System.out.println(
rs.getInt(1)+"\t"+
rs.getString(2)+"\t"+
rs.getString(3)+"\t"+
rs.getDouble(7)
);

}

con.close();

}

catch(Exception e){

System.out.println(e);

}

}



public void updateBonus(
int id,
double bonus){

try{

Connection con=
DBconnection.getConnection();

String sql=
"update employee set bonus=? where emp_id=?";

PreparedStatement pst=
con.prepareStatement(sql);

pst.setDouble(1,bonus);
pst.setInt(2,id);

pst.executeUpdate();

System.out.println(
"Bonus Updated");

con.close();

}

catch(Exception e){

System.out.println(e);

}

}



public void deleteEmployee(
int id){

try{

Connection con=
DBconnection.getConnection();

String sql=
"delete from employee where emp_id=?";

PreparedStatement pst=
con.prepareStatement(sql);

pst.setInt(1,id);

pst.executeUpdate();

System.out.println(
"Employee Deleted");

con.close();

}

catch(Exception e){

System.out.println(e);

}

}

}