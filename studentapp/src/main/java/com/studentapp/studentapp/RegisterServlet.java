package com.studentapp.studentapp;

import java.io.IOException;

import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class RegisterServlet
 */
//@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor.
     */
    public RegisterServlet() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String name=request.getParameter("name");
		String email=request.getParameter("email");
		String password = request.getParameter("password");
		String course=request.getParameter("course");
		
		try {
			
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("insert into students values(?,?,?,?)");
			
			ps.setString(1,name);
			ps.setString(2,email);
			ps.setString(3, password);
			ps.setString(4, course);
			
			int i = ps.executeUpdate();
			
			if(i>0) {
				
				response.sendRedirect("Login.html");
			}
		}catch(Exception e) {
			e.printStackTrace();
			}

		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
