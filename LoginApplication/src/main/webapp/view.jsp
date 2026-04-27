<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix = "s" uri = "/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>USERS</title>
</head>
<body>
	<h2>User List</h2>

    <table border="1">
    <tr>
    <th>Username</th>
    <th>Password</th>
    <th>Name</th>
    <th>Delete</th>
    </tr>

    <s:iterator value="userList">
    <tr>
    <td><s:property value="username"/></td>
    <td><s:property value="password"/></td>
    <td><s:property value="name"/></td>
    <td>
     <a href="deleteUser?username=<s:property value='username'/>">Delete</a>
    </td>
    </tr>
    </s:iterator>

     </table>
	
</body>
</html>