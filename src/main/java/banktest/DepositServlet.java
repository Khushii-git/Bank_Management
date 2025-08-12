package banktest;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/DepositServlet")
public class DepositServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accountNumber = request.getParameter("accountNumber");
        String pin = request.getParameter("pin");
        String amountStr = request.getParameter("amount");

        try {
            if (accountNumber == null || pin == null || amountStr == null ||
                accountNumber.trim().isEmpty() || pin.trim().isEmpty() || amountStr.trim().isEmpty()) {
                request.setAttribute("msg", "All fields are required.");
                request.getRequestDispatcher("deposit.jsp").forward(request, response);
                return;
            }

            long accNum = Long.parseLong(accountNumber.trim());
            int atmPin = Integer.parseInt(pin.trim());
            double amount = Double.parseDouble(amountStr.trim());

            if(amount <= 0){
                request.setAttribute("msg", "Amount must be greater than zero.");
                request.getRequestDispatcher("deposit.jsp").forward(request, response);
                return;
            }

            DepositDAO dao = new DepositDAO();
            int success = dao.depositAmount(accNum, atmPin, amount);

            if (success > 0) {
                request.setAttribute("msg", "Deposit successful! ₹" + amount + " has been added.");
            } else {
                request.setAttribute("msg", "Deposit failed. Check account number and ATM PIN.");
            }

        } catch (NumberFormatException e) {
            request.setAttribute("msg", "Please enter valid numeric values.");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("msg", "Internal error occurred. Try again later.");
        }

        request.getRequestDispatcher("deposit.jsp").forward(request, response);
    }
}
