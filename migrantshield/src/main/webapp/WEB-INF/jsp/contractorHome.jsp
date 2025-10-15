<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Hello Contractor</h2>

<a href="${pageContext.request.contextPath}/contractor/profile/${contractor.id}">
    View Profile
</a>
<a href="${pageContext.request.contextPath}/job/add">
    Add Job
</a>
</body>
</html>