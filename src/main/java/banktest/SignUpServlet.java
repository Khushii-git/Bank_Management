package banktest;

import jakarta.servlet.http.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@SuppressWarnings("serial")
@WebServlet("/SignupServlet")
public class SignUpServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        // Fetch form parameters
        String fullName = request.getParameter("fullname");
        String userName = request.getParameter("username");
        String passWord = request.getParameter("password");
        String conPass = request.getParameter("confirmPassword");
        String eMail = request.getParameter("email");
        String address = request.getParameter("address");

        long pinCode = 0;
        try {
            pinCode = Long.parseLong(request.getParameter("pincode"));
        } catch (NumberFormatException e) {
            request.setAttribute("msg", "Invalid pincode.");
            request.getRequestDispatcher("Register.jsp").forward(request, response);
            return;
        }

        // Validate password confirmation
        if (!passWord.equals(conPass)) {
            request.setAttribute("msg", "Passwords do not match. Please try again.");
            request.getRequestDispatcher("Register.jsp").forward(request, response);
            return;
        }

        // Create bean and set attributes
        BankingBean bb = new BankingBean();
        bb.setFull_name(fullName);
        bb.setUsername(userName);
        bb.setPassword(passWord);
        bb.setConfirm_pass(conPass);
        bb.setEmail(eMail);
        bb.setAddress(address);
        bb.setPincode(pinCode);

        try {
            int userId = SignUpDAO.signup(bb); 

            if (userId > 0) {
                bb.setUserId(userId);
                HttpSession session = request.getSession();
                session.setAttribute("user", bb); // store entire bean in session

                request.setAttribute("msg", "Registered Successfully!");
                request.getRequestDispatcher("login.html").forward(request, response);
            } else {
                request.setAttribute("msg", "Registration failed. Try again.");
                request.getRequestDispatcher("Register.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("msg", "Something went wrong. Try again later.");
            request.getRequestDispatcher("Register.jsp").forward(request, response);
        }
    }
}
