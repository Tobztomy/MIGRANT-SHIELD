<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Welcome to Police Station Home</h2>


    <a href="${pageContext.request.contextPath}/station/profile/${station.id}">
        <button>View Profile</button>
    </a>
    <a href="${pageContext.request.contextPath}/viewRequests">
        <button>View Profile</button>               
    </a>
    <a href="${pageContext.request.contextPath}/migrantCardsByStation?stationId=${station.id}">
    <button>View Cards</button>               
</a>

	<a href="${pageContext.request.contextPath}/crime/add">
        <button>Report Crime</button>               
    </a>
    <a href="${pageContext.request.contextPath}/crime/view">
        <button>Reported Crime</button>               
    </a>
    
    

    

</body>
</html>