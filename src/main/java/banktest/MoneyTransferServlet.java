package banktest;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@SuppressWarnings("serial")
@WebServlet("/MoneyTransferServlet")
public class MoneyTransferServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("login.html");
            return;
        }

        int fromUserId = (int) session.getAttribute("userId");

        try {
            int toAccount = Integer.parseInt(request.getParameter("toAccount"));
            int pin = Integer.parseInt(request.getParameter("pin"));
            double amount = Double.parseDouble(request.getParameter("amount"));

            boolean success = MoneyTransferDAO.transferMoney(fromUserId, toAccount, pin, amount);

            String message;
            if (success) {
                message = "Transfer successful!";
            } else {
                message = "Transfer failed: Invalid account number, PIN, or insufficient balance.";
            }

            request.setAttribute("msg", message);
            RequestDispatcher rd = request.getRequestDispatcher("transfer.jsp");
            rd.forward(request, response);

        } catch (NumberFormatException e) {
            
            request.setAttribute("msg", "Invalid input format! Please enter correct values.");
            RequestDispatcher rd = request.getRequestDispatcher("transfer.jsp");
            rd.forward(request, response);
        }
    }
}
