<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head><title>Admin Dashboard</title></head>
<body>
    <h2>Admin Dashboard - Employee List</h2>
    
    Sort By: 
    <a href="EmployeeServlet?action=list&sortBy=name">Name</a> | 
    <a href="EmployeeServlet?action=list&sortBy=department">Department</a> | 
    <a href="EmployeeServlet?action=list&sortBy=salary">Salary</a>

    <table border="1" cellpadding="10" style="margin-top:20px;">
        <tr>
            <th>ID</th><th>Name</th><th>Department</th><th>Salary</th><th>Email</th><th>Actions</th>
        </tr>
        <c:forEach var="emp" items="${empList}">
            <tr>
                <td>${emp.id}</td>
                <td>${emp.name}</td>
                <td>${emp.department}</td>
                <td>${emp.salary}</td>
                <td>${emp.email}</td>
                <td>
                    <a href="EmployeeServlet?action=delete&id=${emp.id}">Delete</a>
                </td>
            </tr>
        </c:forEach>
    </table>

    <div style="margin-top:20px;">
        <c:if test="${currentPage > 1}">
            <a href="EmployeeServlet?action=list&page=${currentPage - 1}&sortBy=${sortBy}">Previous</a>
        </c:if>
        Page ${currentPage}
        <a href="EmployeeServlet?action=list&page=${currentPage + 1}&sortBy=${sortBy}">Next</a>
    </div>

    <hr>
    <h3>Add New Employee</h3>
    <form action="EmployeeServlet" method="post">
        Name: <input type="text" name="name" required><br>
        Dept: <input type="text" name="department" required><br>
        Salary: <input type="number" name="salary" required><br>
        Email: <input type="email" name="email" required><br><br>
        <input type="submit" value="Add Employee">
    </form>
</body>
</html>