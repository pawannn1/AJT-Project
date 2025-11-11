<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Library Management System</title>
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
        <h1 class="text-center">Library Management System</h1>
        
        <div class="dashboard-cards">
            <div class="card stat-card">
                <h3>${totalBooks}</h3>
                <p>Total Books</p>
            </div>
            
            <div class="card stat-card">
                <h3>${totalMembers}</h3>
                <p>Total Members</p>
            </div>
            
            <div class="card stat-card">
                <h3>${issuedBooks}</h3>
                <p>Books Currently Issued</p>
            </div>
        </div>
        
        <div class="card">
            <h2>Quick Actions</h2>
            <div class="text-center">
                <a href="${pageContext.request.contextPath}/books" class="btn btn-primary">Manage Books</a>
                <a href="${pageContext.request.contextPath}/members" class="btn btn-primary">Manage Members</a>
                <a href="${pageContext.request.contextPath}/issue" class="btn btn-primary">Issue Book</a>
            </div>
        </div>
    </div>
</body>
</html>