<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
hello migrant
<a href="${pageContext.request.contextPath}/migrant/profile/${migrant.id}">View Profile</a>

<a href="${pageContext.request.contextPath}/job/migrant/list">View Jobs</a>
</body>
</html>