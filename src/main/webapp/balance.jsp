<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="banktest.BankingBean" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1" />
    <title>Check Balance</title>
</head>
<body>
<%
    BankingBean user = (BankingBean) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.html"); 
        return;
    }

    String balance = (String) request.getAttribute("balance");
    String error = (String) request.getAttribute("error");
%>

<% if (error != null) { %>
    <p style="color: red; font-weight: bold; text-align: center;"><%= error %></p>
<% } else if (balance != null) { %>
    <p style="color: green; font-weight: bold; text-align: center;">
        Your Current Balance is: ₹ <%= balance %>
    </p>
<% } 
%>

<%@ include file="balance.html" %>
</body>
</html>
