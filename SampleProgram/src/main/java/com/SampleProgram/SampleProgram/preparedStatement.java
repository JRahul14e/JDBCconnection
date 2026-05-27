package com.SampleProgram.SampleProgram;

import java.sql.*;

public class preparedStatement {
	public static void main(String[] args) {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con  = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee","root","root");
			
			PreparedStatement ps= con.prepareStatement("insert into employee values(?,?,?,?,?)");
			
			ps.setInt(1,5);
			ps.setString(2,"name");
			ps.setString(3,"hyd");
			ps.setString(4,"123456789");
			ps.setString(5, "address");
			
			int result = ps.executeUpdate();
			
			if(result>0) {
				System.out.println("Data inserted");
			}else {
				System.out.println("failed");
			}
		}catch(Exception e) {e.printStackTrace();}
	}
	

}
