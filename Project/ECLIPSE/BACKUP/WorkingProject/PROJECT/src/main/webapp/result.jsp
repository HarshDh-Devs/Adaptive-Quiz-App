
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
    <title>Result</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <div class="container">
        <div class="result-box">
            <h1>Quiz Results</h1>
            <div class="score-display">
                ${score}%
            </div>
            <p>New Difficulty Level: ${newDifficulty}</p>
            <div class="navigation-links">
                <a href="home">Return to Dashboard</a>
                <a href="quiz?difficulty=${newDifficulty}">Try Again</a>
            </div>
        </div>
    </div>
</body>
</html>