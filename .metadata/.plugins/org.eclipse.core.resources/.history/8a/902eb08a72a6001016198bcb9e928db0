<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Migrant Card Requests</h2>

<table border="1">
    <tr>
        <th>Card ID</th>
        <th>Migrant Name</th>
        <th>Applied Date</th>
        <th>Status</th>
        <th>Action</th>
    </tr>

    <c:forEach var="card" items="${cards}">
        <tr>
            <td>${card.cardId}</td>
            <td>${card.migrant.name}</td>
            <td>${card.cardAppliedDate}</td>
            <td>${card.cardStatus}</td>
        </tr>
    </c:forEach>
</table>


</body>
</html>