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
<h2>Registered Police Stations</h2>

<table>
    <thead>
        <tr>
            <th>ID</th>
            <th>Station Name</th>
            <th>Location</th>
            <th>District</th>
            <th>State</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="station" items="${stations}">
            <tr>
                <td>${station.id}</td>
                <td>${station.name}</td>
                <td>${station.location}</td>
                <td>${station.district}</td>
                <td>${station.state}</td>
               
            </tr>
        </c:forEach>
    </tbody>
</table>
</body>
</html>