<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Return Book - Library Management System</title>
    <link rel="stylesheet" href="../css/style.css">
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
        <h1>Return Book</h1>
        
        <c:if test="${not empty message}">
            <div class="message success">${message}</div>
        </c:if>
        
        <c:if test="${not empty error}">
            <div class="message error">${error}</div>
        </c:if>
        
        <div class="card">
            <h2>Currently Issued Books</h2>
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>Book Title</th>
                            <th>Member Name</th>
                            <th>Issue Date</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="issued" items="${issuedBooks}">
                            <tr>
                                <td>${issued.book.title}</td>
                                <td>${issued.member.name}</td>
                                <td><fmt:formatDate value="${issued.issueDate}" pattern="yyyy-MM-dd"/></td>
                                <td>
                                    <form action="${pageContext.request.contextPath}/issue/return" method="post">
                                        <input type="hidden" name="issuedBookId" value="${issued.id}">
                                        <button type="submit" class="btn btn-primary">Return Book</button>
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