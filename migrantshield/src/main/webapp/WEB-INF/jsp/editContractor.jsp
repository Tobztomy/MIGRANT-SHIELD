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
<h2>Edit Contractor Profile</h2>

<c:if test="${contractor != null}">
<form action="${pageContext.request.contextPath}/contractor/edit" method="post" enctype="multipart/form-data">
    <input type="hidden" name="id" value="${contractor.id}" />
    <input type="hidden" name="user.id" value="${contractor.user.id}" />

    <p>Name: <input type="text" name="name" value="${contractor.name}" required/></p>
    <p>Aadhaar No: <input type="text" name="aadhaarNo" value="${contractor.aadhaarNo}" required/></p>
    <p>Phone: <input type="text" name="phoneNo" value="${contractor.phoneNo}" required/></p>
    <p>Location: <input type="text" name="location" value="${contractor.location}" required/></p>
    <p>District: <input type="text" name="district" value="${contractor.district}" required/></p>
    <p>License No: <input type="text" name="licenseNo" value="${contractor.licenseNo}" required/></p>

    <!-- Current Photo -->
    <p>Current Photo:</p>
    <c:if test="${contractor.photo != null}">
        <img src="${pageContext.request.contextPath}/uploads/${contractor.photo}" 
             alt="Contractor Photo" style="width:150px; height:150px; object-fit:cover;"/><br/>
    </c:if>
    <p>Change Photo: <input type="file" name="photoFile"/></p>

    <!-- Police Station -->
    <p>Police Station:
        <select name="policeStation.id">
            <c:forEach var="station" items="${stations}">
                <option value="${station.id}" 
                    <c:if test="${contractor.policeStation.id == station.id}">selected</c:if>>
                    ${station.name}
                </option>
            </c:forEach>
        </select>
    </p>

    <p>Username: <input type="text" name="user.username" value="${contractor.user.username}" required/></p>
    <p>Password: <input type="password" name="user.password" value="${contractor.user.password}" required/></p>

    <button type="submit">Update Profile</button>
</form>
</c:if>

<c:if test="${contractor == null}">
    <p style="color:red;">Contractor not found!</p>
</c:if>


</body>
</html>