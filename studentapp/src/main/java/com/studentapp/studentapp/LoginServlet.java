package com.studentapp.studentapp;

import java.io.IOException;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.Servlet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class LoginServlet
 */
//@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet implements Servlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor.
     */
    public LoginServlet() {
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
		String email = request.getParameter("emai1");
		String password = request. getParameter("password");

		try {

			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("select * from students where email=? and password=?");

			ps.setString(1, email);
			ps.setString(2, password);

			ResultSet rs = ps.executeQuery();

			if(rs.next()) {

				HttpSession session = request.getSession();

				session.setAttribute("name",rs.getString("name"));
				session.setAttribute("email",rs.getString("email"));
				session.setAttribute("password",rs.getString("password"));
				session.setAttribute("course",rs.getString("course"));

				response.sendRedirect("Profile.jsp");
			}
			else {
				response.getWriter().println("Invalid Credentials");
			}
		}catch(Exception e) {e.printStackTrace();}
		
		response.getWriter().println("Login Successful");


		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

}
