package banktest;
import jakarta.servlet.http.*;
import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;

@SuppressWarnings("serial")
@WebServlet("/ResetPasswordServlet")
public class ForgotPassServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String userName = req.getParameter("username");
		String passWord = req.getParameter("newPassword");
		String conPass = req.getParameter("confirmPassword");
		
		BankingBean bb = new BankingBean();
		bb.setUsername(userName);
		bb.setNewPassword(passWord);
		bb.setConNewPassword(conPass);
		
		ForgotPassDAO forg = new ForgotPassDAO();
		if (!passWord.equals(conPass)) {
            req.setAttribute("msg", "Passwords do not match. Please try again.");
            req.getRequestDispatcher("login.html").forward(req, res);
            return;
        }
		try {
			int k = ForgotPassDAO.forgot(bb);
			if(k > 0) {
				req.setAttribute("msg","Password Changed Successfully");
				req.getRequestDispatcher("ForgotPass.jsp").forward(req, res);
			} else {
				req.setAttribute("msg","Something went wrong. Try again later");
				req.getRequestDispatcher("ForgotPass.jsp").forward(req, res);
			}
		} catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("msg", "Something went wrong. Try again later.");
            req.getRequestDispatcher("SignUp.jsp").forward(req, res);
        }
	}

}
