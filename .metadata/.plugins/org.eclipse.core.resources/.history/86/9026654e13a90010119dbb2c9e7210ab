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
<h2 style="text-align:center;">Migrant List</h2>

<c:if test="${not empty migrants}">
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Phone</th>
                <th>District</th>
                <th>Police Station</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="migrant" items="${migrants}">
                <tr>
                    <td>${migrant.id}</td>
                    <td>${migrant.name}</td>
                    <td>${migrant.phoneNo}</td>
                    <td>${migrant.district}</td>
                    <td>${migrant.policeStation.name}</td>
                    <td>
                        <a class="button" href="${pageContext.request.contextPath}/admin/migrant/profile/${migrant.id}">View Profile</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</c:if>

<c:if test="${empty migrants}">
    <p style="text-align:center;">No migrants found.</p>
</c:if>
</body>
</html>