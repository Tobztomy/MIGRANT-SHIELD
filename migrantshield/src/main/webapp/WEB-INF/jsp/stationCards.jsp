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
<h2>Pending Job Cards</h2>
<table border="1">
    <tr>
        <th>Card ID</th>
        <th>Migrant Name</th>
        <th>Contractor Name</th>
        <th>Status</th>
        <th>Job Card PDF File</th>
    </tr>
    <c:forEach var="card" items="${migrantCards}">
        <tr>
            <td>${card.cardId}</td>
            
            <td>
            <a class="button" href="${pageContext.request.contextPath}/station/migrantProfile/${card.migrant.id}">${card.migrant.name}</a>
            </td>
            <td>${card.contractor.name}</td>
            
            
           <td>${card.cardStatus}
                <a href="${pageContext.request.contextPath}/approveCard?cardId=${card.cardId}">
				    <button>Approve</button>
				</a>

                <!-- Optional: Reject Card -->
                <a href="${pageContext.request.contextPath}/rejectCard?cardId=${card.cardId}">
                    <button>Reject</button>
                </a>
            </td>
            
            
            
            
           <td>
			    <c:choose>
			        <c:when test="${card.pdfFile != null}">
			            <a href="${pageContext.request.contextPath}/downloadPdf?cardId=${card.cardId}" target="_blank">View PDF</a>
			        </c:when>
			        <c:otherwise>
			            PDF not generated
			        </c:otherwise>
			    </c:choose>
			</td>

        </tr>
    </c:forEach>
</table>

</body>
</html>