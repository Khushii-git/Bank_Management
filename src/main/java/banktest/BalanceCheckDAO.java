package banktest;

import java.sql.*;

public class BalanceCheckDAO {

    
    private int getAccountIdByUserId(int userId) throws SQLException {
        int accountId = -1;
        Connection conn = DBConnection.getCon();
        String sql = "SELECT account_id FROM bank_accounts WHERE user_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            accountId = rs.getInt("account_id");
        }
        rs.close();
        ps.close();
        conn.close();
        return accountId;
    }

    // Validate ATM Pin using userId
    public boolean validateATMPin(int userId, String enteredPin) {
        boolean isValid = false;
        try {
            int accountId = getAccountIdByUserId(userId);
            if (accountId == -1) return false;

            Connection conn = DBConnection.getCon();
            String sql = "SELECT atm_pin FROM bank_accounts WHERE account_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, accountId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String actualPin = rs.getString("atm_pin");
                if (actualPin.equals(enteredPin)) {
                    isValid = true;
                }
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return isValid;
    }

    // Get balance by userId
    public double getBalanceByUserId(int userId) {
        double balance = 0.0;
        try {
            int accountId = getAccountIdByUserId(userId);
            if (accountId == -1) return 0.0;

            Connection conn = DBConnection.getCon();
            String sql = "SELECT balance FROM account_balance WHERE account_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, accountId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                balance = rs.getDouble("balance");
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return balance;
    }
}
