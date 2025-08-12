package banktest;

import java.sql.*;

public class SignUpDAO {
    public static int signup(BankingBean bb) {
        int generatedUserId = -1;
        try {
            Connection con = DBConnection.getCon();
            String sql = "INSERT INTO users (id, fullname, username, email, password, confirm_password, address, pincode) " +
                         "VALUES (USER_SEQ.NEXTVAL, ?, ?, ?, ?, ?, ?, ?)";
            String[] generatedColumns = {"id"};  

            PreparedStatement ps = con.prepareStatement(sql, generatedColumns);
            ps.setString(1, bb.getFull_name());
            ps.setString(2, bb.getUsername());
            ps.setString(3, bb.getEmail());
            ps.setString(4, bb.getPassword());
            ps.setString(5, bb.getConfirm_pass());
            ps.setString(6, bb.getAddress());
            ps.setLong(7, bb.getPincode());

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    generatedUserId = rs.getInt(1); 
                }
                rs.close();
            }
            ps.close();
            con.close();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return generatedUserId;
    }
}
