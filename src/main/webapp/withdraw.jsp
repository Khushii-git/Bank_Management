<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="banktest.BankingBean" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Withdraw Money</title>
</head>
<body>
<%
    BankingBean user = (BankingBean) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.html"); // Redirect if no user logged in
        return;
    }
    String msg = (String) request.getAttribute("msg");
%>

<% if (msg != null) { %>
    <p style="color: green; font-weight: bold; text-align: center;"><%= msg %></p>
<% } %>

<%@ include file="withdraw.html" %>
</body>
</html>
