<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, banktest.BankingBean, banktest.TransactionHistoryDAO" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>Transaction History</title>
    <link rel="stylesheet" href="transactionHistory.css" />
</head>
<body>

<%
    
    BankingBean user = (BankingBean) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.html");
        return;
    }

    int accountId = user.getUserId();
    List<BankingBean> transactions = TransactionHistoryDAO.getTransactionsByUserId(accountId);
%>

<h1 class="heading">Transaction History</h1>

<table class="transaction-table">
    <thead>
        <tr>
            <th>ID</th>
            <th>Type</th>
            <th>Amount</th>
            <th>Previous Balance</th>
            <th>New Balance</th>
            <th>Date</th>
            <th>Time</th>
        </tr>
    </thead>
    <tbody>
        <%
            if (transactions != null && !transactions.isEmpty()) {
                for (BankingBean t : transactions) {
        %>
        <tr>
            <td><%= t.getTransactionId() %></td>
            <td><%= t.getTransactionType() %></td>
            <td><%= t.getAmount() %></td>
            <td><%= t.getPreviousBalance() %></td>
            <td><%= t.getNewBalance() %></td>
            <td><%= t.getDate() %></td>
            <td><%= t.getTime() %></td>
        </tr>
        <%
                }
            } else {
        %>
        <tr>
            <td colspan="7" class="no-transactions">No transactions found.</td>
        </tr>
        <%
            }
        %>  
    </tbody>
</table>

        <div class="back-button-container">
                <button class="back-btn" onclick="window.location.href='dashboard.jsp'"> Back to Dashboard</button>
        </div>
</body>
</html>
