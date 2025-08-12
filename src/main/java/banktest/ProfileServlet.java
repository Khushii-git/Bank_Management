package banktest;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@SuppressWarnings("serial")
@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            return;
        }

        BankingBean user = (BankingBean) session.getAttribute("user");
        int userId = user.getUserId();

        ProfileDAO dao = new ProfileDAO();
        BankingBean profile = dao.getProfile(userId);

        if (profile != null) {
            request.setAttribute("profile", profile);  // profile info
            request.setAttribute("user", user);        // for account info
            RequestDispatcher rd = request.getRequestDispatcher("profile.jsp");
            rd.forward(request, response);
        } else {
            response.getWriter().println("Profile not found!");
        }
    }
}
