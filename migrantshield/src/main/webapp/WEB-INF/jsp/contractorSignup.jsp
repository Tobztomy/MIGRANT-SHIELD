<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Contractor Registration</h2>
<form:form action="/signup/contractor" method="post" modelAttribute="contractor" enctype="multipart/form-data">
 	<form:hidden path="id" />
    <label for="name">Name:</label>
    <form:input path="name" id="name" placeholder="Enter name" required="true"/><br/><br/>

	<label for="aadhaarNo">Aadhaar Number:</label>
    <form:input path="aadhaarNo" id="aadhaarNo" placeholder="Enter Aadhaar number" required="true"/><br/><br/>

	<!-- Photo Upload -->
    <label for="photo">Upload Photo:</label>
    <input type="file" id="photo" name="photoFile" accept="image/*" required="true"/><br/><br/>
    
    <label for="location">Location:</label>
    <form:input path="location" id="location" placeholder="Enter location" required="true"/><br/><br/>

    <label for="district">District:</label>
    <form:input path="district" id="district" placeholder="Enter district" required="true"/><br/><br/>

    <label for="phoneNo">Phone Number:</label>
    <form:input path="phoneNo" id="phoneNo" placeholder="Enter phone number" required="true"/><br/><br/>

    <label for="licenseNo">License Number:</label>
    <form:input path="licenseNo" id="licenseNo" placeholder="Enter license number" required="true"/><br/><br/>
    
    <label for="username">Username:</label>
    <form:input path="user.username" id="username" placeholder="Enter username" required="true"/><br/><br/>

    <label for="password">Password:</label>
    <form:password path="user.password" id="password" placeholder="Enter password" required="true"/><br/><br/>

    <label for="policeStation">Select Police Station:</label>
    <form:select path="policeStation.id" id="policeStation" required="true">
        <form:option value="" label="--Select Station--"/>
        <form:options items="${stations}" itemValue="id" itemLabel="name"/>
    </form:select><br>

    <button type="submit">Register</button>
</form:form>
</body>
</html>