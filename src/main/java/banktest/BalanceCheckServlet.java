package banktest;

import java.io.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.*;

@SuppressWarnings("serial")
@WebServlet("/BalanceCheckServlet")
public class BalanceCheckServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String atmPin = request.getParameter("atmPin");

        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("userId") != null) {
            int userId = (int) session.getAttribute("userId");

            BalanceCheckDAO dao = new BalanceCheckDAO();
            boolean isPinCorrect = dao.validateATMPin(userId, atmPin); 

            if (isPinCorrect) {
                double balance = dao.getBalanceByUserId(userId);  
                request.setAttribute("balance", String.format("%.2f", balance));
            } else {
                request.setAttribute("error", "Invalid ATM PIN. Please try again.");
            }
            request.getRequestDispatcher("balance.jsp").forward(request, response);
        } else {
            response.sendRedirect("login.html");
        }
    }
}
