package banktest;

import java.sql.*;

public class AddAccountDAO {
    public int addBankAccount(BankingBean bb, int userId) {
        int rows = 0;
        Connection con = null;
        PreparedStatement psAccount = null;
        PreparedStatement psBalance = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getCon();

            String sql = "INSERT INTO bank_accounts (account_id, user_id, account_type, bank_name, account_number, ifsc_code, account_holder_name, atm_pin, mobile_number, terms_accepted, created_at) "
                       + "VALUES (Bank_Account_Seq.NEXTVAL, ?, ?, ?, ?, ?, ?, ?, ?, ?, sysdate)";

            psAccount = con.prepareStatement(sql, new String[] { "account_id" });

            psAccount.setInt(1, userId);
            psAccount.setString(2, bb.getAccTypeBank());
            psAccount.setString(3, bb.getBankName());
            psAccount.setLong(4, bb.getAccNumBank());
            psAccount.setString(5, bb.getIfscCode());
            psAccount.setString(6, bb.getAccNameBank());
            psAccount.setInt(7, bb.getAtmPin());
            psAccount.setLong(8, bb.getMobNo());
            psAccount.setString(9, bb.getTermsCon());

            rows = psAccount.executeUpdate();

            if (rows > 0) {
                // Get the generated account_id
                rs = psAccount.getGeneratedKeys();
                if (rs.next()) {
                    int accountId = rs.getInt(1);

                    // Step 2: Insert into account_balance with 0.00 as starting balance
                    String sqlBalance = "INSERT INTO account_balance (acc_id, balance, account_id, last_transaction_at) VALUES (acc_balance_seq.NEXTVAL, 0.00, ?, SYSDATE)";
                    psBalance = con.prepareStatement(sqlBalance);
                    psBalance.setInt(1, accountId);
                    psBalance.executeUpdate();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            rows = 0;
        } finally {
            try {
                if (rs != null) rs.close();
                if (psAccount != null) psAccount.close();
                if (psBalance != null) psBalance.close();
                if (con != null) con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        return rows;
    }
}
