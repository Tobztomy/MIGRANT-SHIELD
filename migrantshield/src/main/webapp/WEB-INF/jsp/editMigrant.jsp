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
<h2>Edit Migrant Profile</h2>

<c:if test="${migrant != null}">
<form action="${pageContext.request.contextPath}/migrant/edit" method="post" enctype="multipart/form-data">
    <input type="hidden" name="id" value="${migrant.id}" />
    <input type="hidden" name="id" value="${user.id}" />
    <p>Name: <input type="text" name="name" value="${migrant.name}" required/></p>
    <p>Age: <input type="number" name="age" value="${migrant.age}" required/></p>
    <p>Phone: <input type="text" name="phoneNo" value="${migrant.phoneNo}" required/></p>
    <p>Location: <input type="text" name="location" value="${migrant.location}" required/></p>
    <p>District: <input type="text" name="district" value="${migrant.district}" required/></p>
    <p>State: <input type="text" name="state" value="${migrant.state}" required/></p>
    <p>Aadhar No: <input type="text" name="aadhaarNo" value="${migrant.aadhaarNo}" required/></p>
    <!-- Current Photo -->
    <p>Current Photo:</p>
    <c:if test="${migrant.photo != null}">
        <img src="${pageContext.request.contextPath}/uploads/${migrant.photo}" 
             alt="Migrant Photo" style="width:150px; height:150px; object-fit:cover;"/><br/>
    </c:if>
    <p>Change Photo: <input type="file" name="photoFile"/></p>

    <!-- Current Aadhaar -->
    <p>Current Aadhaar:</p>
    <c:if test="${migrant.aadharCard != null}">
        <a href="${pageContext.request.contextPath}/uploads/${migrant.aadharCard}" target="_blank">View Aadhaar</a><br/>
    </c:if>
    <p>Change Aadhaar: <input type="file" name="aadharCardFile"/></p>

    <!-- Police Station -->
    <p>Police Station:
        <select name="policeStation.id">
            <c:forEach var="station" items="${stations}">
                <option value="${station.id}" 
                    <c:if test="${migrant.policeStation.id == station.id}">selected</c:if>>
                    ${station.name}
                </option>
            </c:forEach>
        </select>
    </p>
    
    
    <p>Username: <input type="text" name="user.username" value="${migrant.user.username}" required/></p>
	<p>Password: <input type="password" name="user.password" value="${migrant.user.username}"  required/></p>
    
    <input type="hidden" name="status" value="${migrant.status}" readonly/>

    <button type="submit">Update Profile</button>
</form>
</c:if>

<c:if test="${migrant == null}">
    <p style="color:red;">Migrant not found!</p>
</c:if>
</body>
</html>