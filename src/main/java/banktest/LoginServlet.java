package banktest;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@SuppressWarnings("serial")
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String userName = req.getParameter("username");
        String passWord = req.getParameter("password");

        if (userName == null || passWord == null || userName.trim().isEmpty() || passWord.trim().isEmpty()) {
            res.sendRedirect("login.html?error=empty");
            return;
        }

        BankingBean bb = new BankingBean();
        bb.setUsername(userName.trim());
        bb.setPassword(passWord.trim());

        LoginDAO loginDao = new LoginDAO();
        int userId = loginDao.getUserIdIfValid(bb);

        if (userId > 0) {
            BankingBean fullUser = loginDao.getUserById(userId);

            if (fullUser != null) {
                HttpSession session = req.getSession(true);
                session.setAttribute("user", fullUser);
                session.setAttribute("userId", userId);
                session.setMaxInactiveInterval(900); 
                req.getRequestDispatcher("dashboard.jsp").forward(req, res);
            } else {
                res.sendRedirect("login.html?msg=missingAccount"); 
            }
        } else {
            res.sendRedirect("login.html?msg=invalid");
        }
    }
}
