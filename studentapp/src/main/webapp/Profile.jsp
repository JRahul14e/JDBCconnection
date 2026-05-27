<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Profile</title>
</head>
<body>
<h2>Student Profile</h2>

Name:
<%=session.getAttribute("name") %>>
<br><br>

Email:
<%=session.getAttribute("email") %>>
<br><br>
Course:
<%=session.getAttribute("course") %>>

</body>
</html>