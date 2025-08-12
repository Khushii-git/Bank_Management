package banktest;

import java.sql.*;

public class LoginDAO {

    public int getUserIdIfValid(BankingBean bb) {
        int userId = -1;
        try (Connection con = DBConnection.getCon()) {
            PreparedStatement ps = con.prepareStatement(
                "SELECT id FROM users WHERE username=? AND password=?");
            ps.setString(1, bb.getUsername());
            ps.setString(2, bb.getPassword());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                userId = rs.getInt("id");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return userId;
    }

    public BankingBean getUserById(int userId) {
        BankingBean bb = null;
        try (Connection con = DBConnection.getCon()) {
            PreparedStatement ps = con.prepareStatement(
                "SELECT u.id, u.username, u.fullname, u.email, u.address, " +
                "a.account_number, a.ifsc_code " +
                "FROM users u LEFT JOIN bank_accounts a ON u.id = a.user_id WHERE u.id = ?");
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                bb = new BankingBean();
                bb.setUserId(rs.getInt("id"));
                bb.setUsername(rs.getString("username"));
                bb.setFull_name(rs.getString("fullname"));
                bb.setEmail(rs.getString("email"));
                bb.setAddress(rs.getString("address"));
                bb.setAccNumBank(rs.getLong("account_number"));
                bb.setIfscCode(rs.getString("ifsc_code"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bb;
    }
}
