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
    <h2>Migrant Profile</h2>

    <c:if test="${migrant != null}">
        <img class="profile-photo" src="${pageContext.request.contextPath}/uploads/${migrant.photo}" alt="Migrant Photo" style="width:150px; height:150px;"/><br/>

        <p><strong>Name:</strong> ${migrant.name}</p>
        <p><strong>Age:</strong> ${migrant.age}</p>
        <p><strong>Phone:</strong> ${migrant.phoneNo}</p>
        <p><strong>Location:</strong> ${migrant.location}</p>
        <p><strong>District:</strong> ${migrant.district}</p>
        <p><strong>State:</strong> ${migrant.state}</p>
        <p><strong>Aadhaar No:</strong> ${migrant.aadhaarNo}</p>
        

        
        <p><strong>Username:</strong> ${migrant.user.username}</p>

		<p><strong>Password:</strong> ${migrant.user.password}</p>
        
        <p><strong>Station:</strong> ${migrant.policeStation.name}</p>

        <p><strong>Aadhaar Card:</strong>
        <c:if test="${migrant.aadharCard != null}">
            <a href="${pageContext.request.contextPath}/uploads/${migrant.aadharCard}" target="_blank">View Aadhaar Card</a>
        </c:if>
        </p>
        <p><strong>Current Status:</strong> ${migrant.status}</p>
    </c:if>
    
    <c:if test="${migrant != null}">
    <a href="${pageContext.request.contextPath}/migrant/edit/${migrant.id}">
        <button>Edit Profile</button>
    </a>
	</c:if>

    <c:if test="${migrant == null}">
        <p style="color:red;">Migrant not found.</p>
    </c:if>

   
</div>
</body>
</html>