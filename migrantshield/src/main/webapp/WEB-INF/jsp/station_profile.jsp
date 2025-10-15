<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Police Station Profile</h2>

<c:if test="${station != null}">
    <p><strong>Station Name:</strong> ${station.name}</p>
    <p><strong>Location:</strong> ${station.location}</p>
    <p><strong>District:</strong> ${station.district}</p>
    <p><strong>State:</strong> ${station.state}</p>
    <p><strong>User Name:</strong> ${station.user.username}</p>
    <p><strong>Password:</strong> ${station.user.password}</p>
</c:if>

<c:if test="${station == null}">
    <p style="color:red;">${error}</p>
</c:if>

<!-- Edit Button -->
    <a href="${pageContext.request.contextPath}/station/edit/${station.id}">
        <button>Edit Profile</button>
    </a>
</body>

</body>
</html>