<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix = "s" uri = "/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Updating user</title>
</head>
<body>
	<h1>UPDATE USER</h1>
	<form action="updateUser">
    Username: <input type="text" name="username"><br><br>
    Password: <input type="text" name="password"><br><br>
    Name: <input type="text" name="name"><br><br>
 <input type="submit" value="Update User">
</form>
</body>
</html>