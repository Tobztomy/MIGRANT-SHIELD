<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h2>Edit Police Station</h2>

<c:if test="${station != null}">
<form:form method="post" action="${pageContext.request.contextPath}/station/edit" modelAttribute="station">
    <form:hidden path="id" />

    <p>Station Name: <form:input path="name" required="true"/></p>
    <p>Location: <form:input path="location" required="true"/></p>
    <p>District: <form:input path="district" required="true"/></p>
    <p>State: <form:input path="state" required="true"/></p>

    <p>Username: <input type="text" name="user.username" value="${station.user.username}" required/></p>
	<p>Password: <input type="password" name="user.password" value="${station.user.password}" required/></p>


    <button type="submit">Update Profile</button>
</form:form>
</c:if>

<c:if test="${station == null}">
    <p style="color:red;">${error}</p>
</c:if>


</body>
</html>