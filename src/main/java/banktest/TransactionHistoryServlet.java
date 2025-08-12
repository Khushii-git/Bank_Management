package banktest;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/TransactionHistoryServlet")
public class TransactionHistoryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Integer userId = (Integer) session.getAttribute("user_id");

        if (userId == null) {
            request.setAttribute("msg", "Please log in first.");
            request.getRequestDispatcher("login.html").forward(request, response);
            return;
        }

        TransactionHistoryDAO dao = new TransactionHistoryDAO();
        List<BankingBean> transactions = TransactionHistoryDAO.getTransactionsByUserId(userId);

        request.setAttribute("transactions", transactions);
        request.getRequestDispatcher("transactionHistory.jsp").forward(request, response);
    }
}
