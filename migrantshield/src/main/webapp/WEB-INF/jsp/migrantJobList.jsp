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
        <th>Contractor Name</th>
        <th>Status</th>
        <th>Action</th>
    </tr>
    <c:forEach var="job" items="${jobs}">
        <tr>
            <td>${job.jobId}</td>
            <td>${job.jobDescription}</td>
            <td>${job.jobLocation}</td>
            <td>${job.jobStartDate}</td>
            <td>${job.contractor.name}</td>
            <td>${job.jobStatus}</td>
            <td>
                <form action="${pageContext.request.contextPath}/job/request/${job.jobId}" method="post">
                    <input type="submit" value="Request Job"
                        <c:if test="${job.jobStatus != 'Waiting'}">disabled</c:if> />
                </form>
            </td>
        </tr>
    </c:forEach>
</table>

<a href="/job/accepted">View Accepted Jobs</a>


</body>
</html>