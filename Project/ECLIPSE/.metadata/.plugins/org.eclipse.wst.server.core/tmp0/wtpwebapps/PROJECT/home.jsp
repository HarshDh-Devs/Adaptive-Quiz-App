<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
    <title>Dashboard</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <div class="container">
        <div class="header-section">
            <div class="user-info">
                <h2>Welcome, ${user.username}!</h2>
                <div class="difficulty-badge">
                    Current Difficulty Level: <span>${difficulty}</span>
                </div>
            </div>
            <div class="logout-section">
                <a href="login.jsp" class="logout-btn">Logout</a>
            </div>
        </div>

        <!-- Quiz button section -->
        <div class="quiz-section">
            <form action="quiz" method="get">
                <input type="hidden" name="difficulty" value="${difficulty}">
                <input type="submit" value="Take Quiz" class="btn-submit">
            </form>
        </div>
    </div>
</body>
</html>