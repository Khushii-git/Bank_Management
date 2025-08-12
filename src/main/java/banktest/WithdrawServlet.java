package banktest;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/WithdrawServlet")
public class WithdrawServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accountNumber = request.getParameter("accountNumber");
        String pin = request.getParameter("pin");
        String amountStr = request.getParameter("amount");

        try {
            if (accountNumber == null || pin == null || amountStr == null) {
                request.setAttribute("msg", "Missing form inputs!");
                request.getRequestDispatcher("withdraw.jsp").forward(request, response);
                return;
            }

            long accNum = Long.parseLong(accountNumber);
            int atmPin = Integer.parseInt(pin);
            double amount = Double.parseDouble(amountStr);

            WithdrawDAO dao = new WithdrawDAO();
            int success = dao.withdrawAmount(accNum, atmPin, amount);

            if (success > 0) {
                request.setAttribute("msg", "Withdrawal successful! ₹" + amount + " has been withdrawn.");
            } else {
                request.setAttribute("msg", "Withdrawal failed. Check balance or account details.");
            }

        } catch (NumberFormatException e) {
            request.setAttribute("msg", "Invalid numeric input.");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("msg", "Error: " + e.getMessage());
        }

        request.getRequestDispatcher("withdraw.jsp").forward(request, response);
    }
}
