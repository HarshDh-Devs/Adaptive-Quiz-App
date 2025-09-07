<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
    <title>Error</title>
</head>
<body>
    <h2>Error Occurred</h2>
    <p style="color: red;">${error}</p>
    <a href="home">Return to Home</a>
</body>
</html>