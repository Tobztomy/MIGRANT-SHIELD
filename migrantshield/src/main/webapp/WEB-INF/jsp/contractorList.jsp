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
<h2>Registered Contractors</h2>

<table>
    <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>License No</th>
            <th>Phone</th>
            <th>Location</th>
            <th>District</th>
            <th>Police Station</th>
            <th>Action</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="contractor" items="${contractors}">
            <tr>
                <td>${contractor.id}</td>
                <td>${contractor.name}</td>
                <td>${contractor.licenseNo}</td>
                <td>${contractor.phoneNo}</td>
                <td>${contractor.location}</td>
                <td>${contractor.district}</td>
                <td>${contractor.policeStation.name}</td>
                <td>
                    <a class="btn" href="${pageContext.request.contextPath}/admin/contractor/profile/${contractor.id}">View</a>
                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>

</body>
</html>