package com.ems.controller;
import java.io.IOException;

import com.em.dao.EmployeeDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        EmployeeDAO dao = new EmployeeDAO();
        String role = dao.authenticateUser(user, pass);

        if ("ADMIN".equals(role)) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            session.setAttribute("role", role);
            response.sendRedirect("EmployeeServlet?action=list"); // Send to dashboard
        } else if ("EMPLOYEE".equals(role)) {
            response.sendRedirect("employeeProfile.jsp");
        } else {
            response.sendRedirect("index.jsp?error=Invalid Credentials");
        }
    }
}