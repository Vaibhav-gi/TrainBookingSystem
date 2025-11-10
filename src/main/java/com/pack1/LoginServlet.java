package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet 
{
	@Override
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException
	{
		UserLoginDAO ud=new UserLoginDAO();
		UserBean ub=ud.CheckLogin(req.getParameter("uname"), req.getParameter("upass"));
		
		PrintWriter pw=res.getWriter();
		res.setContentType("text/html");
		
		if(ub==null)
		{
			pw.println("Invalid");
			req.getRequestDispatcher("Login.html").include(req, res);
		}
		else
		{
			pw.println("Valid");
			req.getRequestDispatcher("Booking.html").forward(req, res);
		}
		
	}
	
}
