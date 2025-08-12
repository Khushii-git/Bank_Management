<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration</title>
</head>
<body>
<%
	String data =(String)request.getAttribute("msg");
	out.println(data);
%>
<%@include file="login.html"%>
</body>
</html>