<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="banktest.BankingBean" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Dashboard</title>
</head>
<body>

<%-- Display session-based message --%>
<%
    String msg = (String) session.getAttribute("msg");
    if (msg != null) {
%>
    <p style="color: green; font-weight: bold;"><%= msg %></p>
<%
        session.removeAttribute("msg"); 
    }
%>

<%-- Access user session --%>
<%
    BankingBean bb = (BankingBean) session.getAttribute("user");
    if (bb == null) {
%>
    <h3>Session expired or not logged in. Please login again.</h3>
<%
    } else {
%>
    <h2>Welcome, <%= bb.getUsername() %>!</h2>
<%
    }
%>

<%@ include file="dashboard.html" %>

</body>
</html>
