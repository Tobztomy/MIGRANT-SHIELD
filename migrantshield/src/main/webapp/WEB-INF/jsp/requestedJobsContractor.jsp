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

<h2>Jobs Requested by Migrants</h2>

<table border="1">
    <tr>
        <th>Job ID</th>
        <th>Description</th>
        <th>Location</th>
        <th>Start Date</th>
        <th>Migrant Name</th>
        <th>Status</th>
        <th>Action</th>
        <th>Job Card</th>
    </tr>
    
    <c:forEach var="job" items="${jobs}">
       <tr> 
            <td>${job.jobId}</td>
            <td>${job.jobDescription}</td>
            <td>${job.jobLocation}</td>
            <td>${job.jobStartDate}</td>
            <td>${job.migrant.name}</td>
            <td>${job.jobStatus}</td>
            
            <td>
                <c:choose>
                    <c:when test="${job.jobAction == null or job.jobAction eq 'Not Requested'}">
                        <form action="${pageContext.request.contextPath}/requestJobCard" method="post">
                            <input type="hidden" name="jobId" value="${job.jobId}">
                            <button type="submit">Request for Job Card</button>
                        </form>
                    </c:when>
                    <c:otherwise>
                        ${job.jobAction}
                    </c:otherwise>
                </c:choose>
            </td>
            

    
    
    <!-- Show job card link for this job -->
            <td>
                <c:set var="foundCard" value="false" />
                <c:forEach var="card" items="${migrantCards}">
                    <c:if test="${card.job.jobId == job.jobId}">
                        <c:choose>
                            <c:when test="${card.pdfFile != null}">
                                <a href="${pageContext.request.contextPath}/downloadPdf?cardId=${card.cardId}" target="_blank">
                                    View Job Card
                                </a>
                            </c:when>
                            <c:otherwise>
                                PDF not generated
                            </c:otherwise>
                        </c:choose>
                        <c:set var="foundCard" value="true" />
                    </c:if>
                </c:forEach>

                <c:if test="${!foundCard}">
                    No Job Card Issued
                </c:if>
            </td>
        </tr>
    </c:forEach>
</table>


</body>
</html>