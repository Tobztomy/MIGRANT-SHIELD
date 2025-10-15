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
<h2>All Jobs</h2>

<table border="1">
    <tr>
        <th>Job ID</th>
        <th>Description</th>
        <th>Location</th>
        <th>Start Date</th>
        <th>End Date</th>
        <th>Contractor Name</th>
        <th>Status</th>
    </tr>
    <c:forEach var="job" items="${jobs}">
        <tr>
            <td>${job.jobId}</td>
            <td>${job.jobDescription}</td>
            <td>${job.jobLocation}</td>
            <td>${job.jobStartDate}</td>
            <td>${job.jobEndDate}</td>
            <td>${job.contractor.name}</td>
            <td>${job.jobStatus}</td>
        </tr>
    </c:forEach>
</table>

<a href="/job/add">Add Job</a> 
<a href="${pageContext.request.contextPath}/job/contractor/requests">
    <button type="button">View Requested Jobs</button>
</a>




</body>
</html>