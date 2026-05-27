package com.project.Sample_project;
import java.sql.*;

public class SqlConn {

	public static void main(String[] args) {
		int result=0;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/rahul","root","Sahithya0205");
			Statement stm = con.createStatement();
			result = stm.executeUpdate("insert into employeepersonal values(5,'Vtalent','0987654321','hyd',)");
			if(result>0) {
				System.out.println("Data updated");
			}else {
				System.out.println("Failed to update Data");
			}
			ResultSet rs=stm.executeQuery("select * from employeepersonal");
			while(rs.next()) {
				System.out.println(rs.getInt(1) + "   " +rs.getString(2) + "   " + rs.getString(3)+ "  " + rs.getString(4));
			}
			con.close();
		} catch(Exception e) {
			e.printStackTrace();		
			}
	}

}
