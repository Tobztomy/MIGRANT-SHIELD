<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form:form method="post" modelAttribute="job" action="/job/add">
<form:hidden path="jobId" />
    <table>
        <tr>
            <td>Description:</td>
            <td><form:input path="jobDescription" /></td>
        </tr>
        <tr>
            <td>Location:</td>
            <td><form:input path="jobLocation" /></td>
        </tr>
        <tr>
            <td>Start Date & Time:</td>
            <td><form:input path="jobStartDate" type="date" /></td>
        </tr>
        <tr>
            <td>Start Date & Time:</td>
            <td><form:input path="jobEndDate" type="date" /></td>
        </tr>
        
        <tr>
            <td>Salary offered:</td>
            <td><form:input path="jobSalary"/></td>
        </tr>
        <tr>
            <td colspan="2">
                <input type="submit" value="Add Job" />
            </td>
        </tr>
    </table>
</form:form>

<a href="${pageContext.request.contextPath}/job/list/contractor/${contractor.id}">
    <button type="button">View My Jobs</button>
</a>

</body>
</body>
</html>