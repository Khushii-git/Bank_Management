package banktest;
import java.sql.*;

public class ForgotPassDAO {
         public static int forgot(BankingBean bb) {
        	 int k = 0;
        	 try {
        		 Connection con = DBConnection.getCon();
        		 PreparedStatement ps = con.prepareStatement("update users set password = ?,confirm_password = ? where username = ?");
        		 ps.setString(1,bb.getNewPassword());
        		 ps.setString(2, bb.getConNewPassword());
        		 ps.setString(3, bb.getUsername());
        		 
        		 k = ps.executeUpdate();
        	 } catch(Exception e) {
        		 e.printStackTrace();
        	 } 
        	 return k;
         }
        
}
