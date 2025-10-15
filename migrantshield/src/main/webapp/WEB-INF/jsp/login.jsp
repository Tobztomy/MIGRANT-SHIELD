<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Login</h2>
<form action="/login" method="post" modelAttribute="user">
    Username: <input type="text" name="username"/><br/>
    Password: <input type="password" name="password"/><br/>
    Role: 
    <select name="role">
        <option value="admin">Admin</option>
        <option value="contractor">Contractor</option>
        <option value="migrant">Migrant</option>
        <option value="station">station</option>
    </select><br/>
    <button type="submit">Login</button>
</form>
<p style="color:red;">${error}</p>
</body>
</html>