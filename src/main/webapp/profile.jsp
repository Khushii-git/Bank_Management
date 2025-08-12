<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="banktest.BankingBean, banktest.ProfileDAO" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>User Profile</title>
    <link rel="stylesheet" href="profile.css" />
</head>
<body>

<%
    
    BankingBean sessionUser = (BankingBean) session.getAttribute("user");
    if (sessionUser == null) {
        response.sendRedirect("login.html");
        return;
    }

    ProfileDAO dao = new ProfileDAO();
    BankingBean profile = dao.getProfile(sessionUser.getUserId());
%>

<h1 class="heading">User Profile</h1>

<table class="profile-table">
    <tbody>
        <% if (profile != null) { %>
            <tr><th>Full Name:</th><td><%= profile.getFull_name() %></td></tr>
            <tr><th>Email:</th><td><%= profile.getEmail() %></td></tr>
            <tr><th>Address:</th><td><%= profile.getAddress() %></td></tr>
            <tr><th>Account Number:</th><td><%= sessionUser.getAccNumBank() %></td></tr>
            <tr><th>IFSC Code:</th><td><%= sessionUser.getIfscCode() %></td></tr>
        <% } else { %>
            <tr><td colspan="2" class="no-profile">Profile data not available.</td></tr>
        <% } %>
    </tbody>
</table>


<div style="text-align:center; margin-top: 30px;">
    <a href="dashboard.jsp" class="back-btn">Back to Dashboard</a>
</div>

</body>
</html>
