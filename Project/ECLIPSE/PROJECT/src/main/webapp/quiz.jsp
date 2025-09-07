<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
    <title>Quiz</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <div class="container">
        <h1>Java Knowledge Test</h1>
        <h2>Difficulty Level: ${difficulty}</h2>
        
        <form action="result" method="post" onsubmit="return validateForm()">
            <input type="hidden" name="difficulty" value="${difficulty}">
            
            <c:forEach items="${questions}" var="question" varStatus="loop">
                <div class="question-group">
                    <h3>Question ${loop.index + 1}</h3>
                    <p>${question.questionText}</p>
                    
                    <div class="options">
                        <label>
                            <input type="radio" name="answer${loop.index}" value="1" required>
                            ${question.option1}
                        </label>
                        <label>
                            <input type="radio" name="answer${loop.index}" value="2">
                            ${question.option2}
                        </label>
                        <label>
                            <input type="radio" name="answer${loop.index}" value="3">
                            ${question.option3}
                        </label>
                        <label>
                            <input type="radio" name="answer${loop.index}" value="4">
                            ${question.option4}
                        </label>
                    </div>
                </div>
            </c:forEach>
            
            <div class="form-group">
                <input type="submit" value="Submit Quiz" class="btn-submit">
            </div>
        </form>
    </div>
    
    <script>
    // Previous validation script
    </script>
</body>
</html>