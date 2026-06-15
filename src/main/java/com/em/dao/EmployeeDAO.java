package com.em.dao;
import com.ems.util.DBConnection;
import com.ems.model.Employee;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {
    
    // 1. Authentication
    public String authenticateUser(String username, String password) {
        String role = null;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT role FROM users WHERE username=? AND password=?")) {
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                role = rs.getString("role");
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return role;
    }

    // 2. Add Employee
    public void addEmployee(Employee emp) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("INSERT INTO employees (name, department, salary, email) VALUES (?, ?, ?, ?)")) {
            ps.setString(1, emp.getName());
            ps.setString(2, emp.getDepartment());
            ps.setDouble(3, emp.getSalary());
            ps.setString(4, emp.getEmail());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // 3. View Employees with Pagination & Sorting
    public List<Employee> getEmployees(int offset, int limit, String sortBy) {
        List<Employee> list = new ArrayList<>();
        // Validate sorting column to prevent SQL injection
        String orderColumn = (sortBy.equals("salary") || sortBy.equals("department")) ? sortBy : "name";
        String query = "SELECT * FROM employees ORDER BY " + orderColumn + " ASC LIMIT ? OFFSET ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, limit);
            ps.setInt(2, offset);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Employee e = new Employee();
                e.setId(rs.getInt("emp_id"));
                e.setName(rs.getString("name"));
                e.setDepartment(rs.getString("department"));
                e.setSalary(rs.getDouble("salary"));
                e.setEmail(rs.getString("email"));
                list.add(e);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    // 4. Delete Employee
    public void deleteEmployee(int id) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM employees WHERE emp_id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}