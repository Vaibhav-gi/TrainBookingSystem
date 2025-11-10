package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class UserRegistrationServlet extends HttpServlet 
{
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException 
    {
        String uname = req.getParameter("uname");
        String upass = req.getParameter("upass");

        UserBean ub = new UserBean();
        ub.setU_name(uname);
        ub.setU_pass(upass);

        UserRegistrationDAO dao = new UserRegistrationDAO();
        int rowCount = dao.insertUser(ub);

        PrintWriter pw = res.getWriter();
        res.setContentType("text/html");

        if (rowCount > 0) {
            pw.println("<h2 style='color:green;text-align:center;'>Registration Successful ✅</h2>");
            req.getRequestDispatcher("Login.html").include(req, res);
        } else {
            pw.println("<h2 style='color:red;text-align:center;'>Username already exists or error occurred ❌</h2>");
            req.getRequestDispatcher("Register.html").include(req, res);
        }
    }
}
