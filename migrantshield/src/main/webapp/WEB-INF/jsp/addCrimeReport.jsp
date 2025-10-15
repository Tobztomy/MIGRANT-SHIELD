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

<h2>Add Crime Report</h2>

    <c:if test="${not empty successMessage}">
        <p style="color:green;">${successMessage}</p>
    </c:if>

    <form action="${pageContext.request.contextPath}/crime/save" method="post" modelAttribute="crimeReport">
        <p>
            <label for="crimeFIRNumber">FIR Number:</label>
            <input type="text" name="crimeFIRNumber" id="crimeFIRNumber" value="${crimeReport.crimeFIRNumber}" required/>
        </p>
        <p>
            <label for="migrant">Migrant Name:</label>
            <select name="migrant.id" id="migrant" required>
                <option value="">--Select Migrant--</option>
                <c:forEach var="migrant" items="${migrantList}">
                    <option value="${migrant.id}" ${crimeReport.migrant != null && crimeReport.migrant.id == migrant.id ? 'selected' : ''}>
                        ${migrant.name}
                    </option>
                </c:forEach>
            </select>
        </p>
        <p>
            <label for="crimeType">Crime Type:</label>
            <input type="text" name="crimeType" id="crimeType" value="${crimeReport.crimeType}" required/>
        </p>
        <p>
            <label for="crimeDescription">Crime Description:</label><br/>
            <textarea name="crimeDescription" id="crimeDescription" rows="4" cols="50" required>${crimeReport.crimeDescription}</textarea>
        </p>
        <p>
            <label for="crimeDateReported">Crime Date:</label>
            <input type="date" name="crimeDateReported" id="crimeDateReported" value="${crimeReport.crimeDateReported}" required/>
        </p>
        <p>
            <label for="crimeStatus">Crime Status:</label>
            <select name="crimeStatus" id="crimeStatus" required>
                <option value="">--Select Status--</option>
                <option value="Pending" ${crimeReport.crimeStatus == 'Pending' ? 'selected' : ''}>Pending</option>
                <option value="Investigating" ${crimeReport.crimeStatus == 'Investigating' ? 'selected' : ''}>Investigating</option>
                <option value="Closed" ${crimeReport.crimeStatus == 'Closed' ? 'selected' : ''}>Closed</option>
            </select>
        </p>
        <p>
            <label for="crimeReportedBy">Reported By:</label>
            <input type="text" name="crimeReportedBy" id="crimeReportedBy" value="${crimeReport.crimeReportedBy}" required/>
        </p>
        <p>
            <label for="crimeReportedAt">Reported At:</label>
            <input type="datetime-local" name="crimeReportedAt" id="crimeReportedAt" value="${crimeReport.crimeReportedAt}" />
        </p>
        
        <p>
            <button type="submit">Submit</button>
        </p>
    </form>

</body>
</html>