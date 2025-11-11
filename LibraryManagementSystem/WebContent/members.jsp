<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Members - Library Management System</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <nav class="nav">
        <ul>
            <li><a href="${pageContext.request.contextPath}/">Dashboard</a></li>
            <li><a href="${pageContext.request.contextPath}/books">Books</a></li>
            <li><a href="${pageContext.request.contextPath}/members">Members</a></li>
            <li><a href="${pageContext.request.contextPath}/issue">Issue Book</a></li>
            <li><a href="${pageContext.request.contextPath}/issue/return">Return Book</a></li>
        </ul>
    </nav>
    
    <div class="container">
        <h1>Manage Members</h1>
        
        <div class="card mb-3">
            <h2>Add New Member</h2>
            <form action="${pageContext.request.contextPath}/members" method="post">
                <div class="form-group">
                    <label for="name">Name</label>
                    <input type="text" id="name" name="name" required>
                </div>
                
                <div class="form-group">
                    <label for="email">Email</label>
                    <input type="email" id="email" name="email" required>
                </div>
                
                <div class="form-group">
                    <label for="phone">Phone</label>
                    <input type="text" id="phone" name="phone" required>
                </div>
                
                <button type="submit" class="btn btn-primary">Add Member</button>
            </form>
        </div>
        
        <div class="card">
            <h2>Member List</h2>
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Phone</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="member" items="${members}">
                            <tr>
                                <td>${member.id}</td>
                                <td>${member.name}</td>
                                <td>${member.email}</td>
                                <td>${member.phone}</td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/members/edit?id=${member.id}" class="btn btn-secondary">Edit</a>
                                    <form action="${pageContext.request.contextPath}/members/delete" method="post" style="display: inline;">
                                        <input type="hidden" name="id" value="${member.id}">
                                        <button type="submit" class="btn btn-danger" onclick="return confirm('Are you sure you want to delete this member?')">Delete</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</body>
</html>