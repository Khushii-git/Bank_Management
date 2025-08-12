<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Transfer Result</title>
</head>
<body>
<%
    String msg = (String) request.getAttribute("msg");
%>

<% if (msg != null) { %>
    <h3 style="color: green; text-align: center;"><%= msg %></h3>
<% } %>

<%@ include file="transfer.html" %>
</body>
</html>
