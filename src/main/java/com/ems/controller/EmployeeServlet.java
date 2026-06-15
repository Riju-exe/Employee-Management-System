package com.ems.controller;
import java.io.IOException;
import java.util.List;

import com.em.dao.EmployeeDAO;
import com.ems.model.Employee;
import com.ems.util.EmailUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {
    private EmployeeDAO dao = new EmployeeDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        if (action.equals("list")) {
            // Pagination and Sorting Logic
            int page = 1;
            int recordsPerPage = 5;
            if(request.getParameter("page") != null) {
                page = Integer.parseInt(request.getParameter("page"));
            }
            String sortBy = request.getParameter("sortBy") != null ? request.getParameter("sortBy") : "name";
            
            int offset = (page - 1) * recordsPerPage;
            List<Employee> list = dao.getEmployees(offset, recordsPerPage, sortBy);
            
            request.setAttribute("empList", list);
            request.setAttribute("currentPage", page);
            request.setAttribute("sortBy", sortBy);
            request.getRequestDispatcher("adminDashboard.jsp").forward(request, response);
            
        } else if (action.equals("delete")) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.deleteEmployee(id);
            response.sendRedirect("EmployeeServlet?action=list");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Add new employee
        Employee emp = new Employee();
        emp.setName(request.getParameter("name"));
        emp.setDepartment(request.getParameter("department"));
        emp.setSalary(Double.parseDouble(request.getParameter("salary")));
        emp.setEmail(request.getParameter("email"));

        dao.addEmployee(emp);
        
        // Trigger Email Notification
        EmailUtil.sendEmail(emp.getEmail(), "Welcome to the Company", 
            "Hello " + emp.getName() + ", your employee record has been successfully created.");

        response.sendRedirect("EmployeeServlet?action=list");
    }
}