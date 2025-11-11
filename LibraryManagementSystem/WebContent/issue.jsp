<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Issue Book - Library Management System</title>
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
        <h1>Issue Book</h1>
        
        <c:if test="${not empty message}">
            <div class="message success">${message}</div>
        </c:if>
        
        <c:if test="${not empty error}">
            <div class="message error">${error}</div>
        </c:if>
        
        <div class="card">
            <form action="${pageContext.request.contextPath}/issue" method="post">
                <div class="form-group">
                    <label for="bookId">Select Book</label>
                    <select id="bookId" name="bookId" required>
                        <option value="">Choose a book...</option>
                        <c:forEach var="book" items="${books}">
                            <c:if test="${book.quantity > 0}">
                                <option value="${book.id}">${book.title} by ${book.author} (${book.quantity} available)</option>
                            </c:if>
                        </c:forEach>
                    </select>
                </div>
                
                <div class="form-group">
                    <label for="memberId">Select Member</label>
                    <select id="memberId" name="memberId" required>
                        <option value="">Choose a member...</option>
                        <c:forEach var="member" items="${members}">
                            <option value="${member.id}">${member.name} (${member.email})</option>
                        </c:forEach>
                    </select>
                </div>
                
                <button type="submit" class="btn btn-primary">Issue Book</button>
            </form>
        </div>
    </div>
</body>
</html>