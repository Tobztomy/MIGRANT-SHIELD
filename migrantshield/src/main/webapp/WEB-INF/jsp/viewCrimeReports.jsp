<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
   

    th, td {
        border: 1px solid #333;
       
        text-align: left;
    }

    th {
        background-color: #f2f2f2;
    }

    tr:nth-child(even) {
        background-color: #fafafa;
    }

    h2 {
        margin-top: 20px;
        color: #333;
    }
</style>
</head>
<body>
<h2>Reported Crimes</h2>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Crime Type</th>
                <th>Description</th>
                <th>Date Reported</th>
                <th>Status</th>
                <th>Reported By</th>
                <th>FIR Number</th>
                <th>Migrant Name</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="crime" items="${crimeReports}">
                <tr>
                    <td>${crime.crimeId}</td>
                    <td>${crime.crimeType}</td>
                    <td>${crime.crimeDescription}</td>
                    <td>${crime.crimeDateReported}</td>
                    <td>${crime.crimeStatus}</td>
                    <td>${crime.crimeReportedBy}</td>
                    <td>${crime.crimeFIRNumber}</td>
                    <td>${crime.migrant.name}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>