package banktest;

import jakarta.servlet.http.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@SuppressWarnings("serial")
@WebServlet("/AddAccountServlet")
public class AddAccountServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        BankingBean user = (session != null) ? (BankingBean) session.getAttribute("user") : null;

        if (user == null) {
            request.setAttribute("msg", "Please login first to add a bank account.");
            request.getRequestDispatcher("login.html").forward(request, response);
            return;
        }

        try {
            String accType = request.getParameter("accountType");
            String bankName = request.getParameter("bankName");
            String accNumStr = request.getParameter("accountNumber");
            String ifscStr = request.getParameter("ifscCode");
            String accHolderName = request.getParameter("accountHolderName");
            int atmPin = Integer.parseInt(request.getParameter("atmPin"));
            String mobNoStr = request.getParameter("mobileNumber");
            String terms = request.getParameter("terms");

            if (accType == null || bankName == null || accNumStr == null || ifscStr == null ||
                accHolderName == null || mobNoStr == null || terms == null ||
                accType.isEmpty() || bankName.isEmpty() || accNumStr.isEmpty() ||
                ifscStr.isEmpty() || accHolderName.isEmpty() || mobNoStr.isEmpty() || terms.isEmpty()) {

                request.setAttribute("msg", "All fields are required.");
                request.getRequestDispatcher("AddBankAccount.jsp").forward(request, response);
                return;
            }

            long accNum = Long.parseLong(accNumStr);
            long mobNo = Long.parseLong(mobNoStr);

            BankingBean bb = new BankingBean();
            bb.setAccTypeBank(accType);
            bb.setBankName(bankName);
            bb.setAccNumBank(accNum);
            bb.setIfscCode(ifscStr);
            bb.setAccNameBank(accHolderName);
            bb.setAtmPin(atmPin);
            bb.setMobNo(mobNo);
            bb.setTermsCon(terms);

            AddAccountDAO dao = new AddAccountDAO();
            int result = dao.addBankAccount(bb, user.getUserId());

            if (result > 0) {
                request.setAttribute("msg", "Bank account added successfully!");
            } else {
                request.setAttribute("msg", "Failed to add bank account. Please try again.");
            }

            request.getRequestDispatcher("AddBankAccount.jsp").forward(request, response);

        } catch (NumberFormatException nfe) {
            request.setAttribute("msg", "Please enter valid numeric values for account number and mobile number.");
            request.getRequestDispatcher("AddBankAccount.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("msg", "An error occurred while adding the account.");
            request.getRequestDispatcher("AddBankAccount.jsp").forward(request, response);
        }
    }
}
