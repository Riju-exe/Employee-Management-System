<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%
    // Ensure the user is actually logged in to view this page
    if(session.getAttribute("role") == null || !"EMPLOYEE".equals(session.getAttribute("role"))) {
        response.sendRedirect("index.jsp?error=Please log in as an Employee first.");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Employee Profile</title>
</head>
<body>
    <h2>Welcome to your Employee Profile</h2>
    <p>Hello, <strong><%= session.getAttribute("user") %></strong>!</p>
    
    <div style="border: 1px solid #ccc; padding: 15px; width: 300px;">
        <h3>Your Details:</h3>
        <p><strong>Status:</strong> Active</p>
        <p><strong>System Role:</strong> Standard Employee</p>
    </div>

    <br>
    <form action="LogoutServlet" method="post">
        <a href="index.jsp">Log Out</a>
    </form>
</body>
</html>