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
<div class="container">
    <h2>Contractor Profile</h2>

    <c:if test="${contractor != null}">
        <img class="profile-photo" src="${pageContext.request.contextPath}/uploads/${contractor.photo}" 
             alt="Contractor Photo" style="width:150px; height:150px;"/><br/>

        <p><strong>Name:</strong> ${contractor.name}</p>
        <p><strong>Aadhaar No:</strong> ${contractor.aadhaarNo}</p>
        <p><strong>Phone:</strong> ${contractor.phoneNo}</p>
        <p><strong>Location:</strong> ${contractor.location}</p>
        <p><strong>District:</strong> ${contractor.district}</p>
        <p><strong>License No:</strong> ${contractor.licenseNo}</p>

        <p><strong>Username:</strong> ${contractor.user.username}</p>
        <p><strong>Password:</strong> ${contractor.user.password}</p>

        <p><strong>Police Station:</strong> ${contractor.policeStation.name}</p>
    </c:if>

    <c:if test="${contractor != null}">
        <a href="${pageContext.request.contextPath}/contractor/edit/${contractor.id}">
            <button>Edit Profile</button>
        </a>
    </c:if>

    <c:if test="${contractor == null}">
        <p style="color:red;">Contractor not found.</p>
    </c:if>

</div>
</body>
</html>