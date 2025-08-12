package banktest;

import java.sql.*;

public class ProfileDAO {

    public BankingBean getProfile(int userId) {
        BankingBean bb = null;
        try {
            Connection con = DBConnection.getCon();
            PreparedStatement ps = con.prepareStatement(
                "SELECT fullname, email, address FROM users WHERE id = ?"
            );
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                bb = new BankingBean();
                bb.setUserId(userId);
                bb.setFull_name(rs.getString("fullname"));
                bb.setEmail(rs.getString("email"));
                bb.setAddress(rs.getString("address"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bb;
    }
}
