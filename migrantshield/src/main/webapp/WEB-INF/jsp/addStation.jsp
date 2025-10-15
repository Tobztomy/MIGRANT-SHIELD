<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Add Police Station</h2>

    <div>
        <form:form method="post" action="/admin/addStation" modelAttribute="station">

            
            <form:hidden path="id" id="station_id" />

            <label for="station_name">Station Name:</label>
            <form:input path="name" id="station_name" /><br>

            <label for="station_location">Location:</label>
            <form:input path="location" id="station_location" /><br>

            <label for="station_district">District:</label>
            <form:input path="district" id="station_district" /><br>

            <label for="station_state">State:</label>
            <form:input path="state" id="station_state" /><br>

            <label for="username">Username:</label>
			<form:input path="user.username" id="username" placeholder="Enter username"/><br>
			
			<label for="password">Password:</label>
			<form:password path="user.password" id="password" placeholder="Enter password"/><br>


            <button type="submit">Add Station</button>
        </form:form>

        <p class="msg">${success}</p>
        <p class="error">${error}</p>
    </div>

</body>
</html>