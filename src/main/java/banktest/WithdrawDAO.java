package banktest;

import java.sql.*;

public class WithdrawDAO {
    public int withdrawAmount(long accountNumber, int atmPin, double amount) {
        int result = 0;
        Connection con = null;
        PreparedStatement psSelect = null;
        PreparedStatement psUpdate = null;
        PreparedStatement psInsertTrans = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getCon();
            con.setAutoCommit(false); 

           
            String sqlSelect = "SELECT ab.balance, b.account_id " +
                               "FROM bank_accounts b " +
                               "JOIN account_balance ab ON b.account_id = ab.account_id " +
                               "WHERE b.account_number = ? AND b.atm_pin = ?";

            psSelect = con.prepareStatement(sqlSelect);
            psSelect.setLong(1, accountNumber);
            psSelect.setInt(2, atmPin);

            rs = psSelect.executeQuery();

            if (rs.next()) {
                double currentBalance = rs.getDouble("balance");
                int accountId = rs.getInt("account_id");

                if (currentBalance >= amount) {
                    double newBalance = currentBalance - amount;

                    
                    String sqlUpdate = "UPDATE account_balance SET balance = ? WHERE account_id = ?";
                    psUpdate = con.prepareStatement(sqlUpdate);
                    psUpdate.setDouble(1, newBalance);
                    psUpdate.setInt(2, accountId);

                    int updateResult = psUpdate.executeUpdate();  

                    if (updateResult == 1) {
                   
                        String sqlInsertTrans = "INSERT INTO transaction_history " +
                                                "(transaction_id, account_id, transaction_type, amount, balance_before, balance_after, transaction_date, transaction_time) " +
                                                "VALUES (transaction_seq.NEXTVAL, ?, 'Withdrawal', ?, ?, ?, SYSDATE, TO_CHAR(SYSDATE, 'HH24:MI:SS'))";

                        psInsertTrans = con.prepareStatement(sqlInsertTrans);
                        psInsertTrans.setInt(1, accountId);
                        psInsertTrans.setDouble(2, amount);
                        psInsertTrans.setDouble(3, currentBalance);
                        psInsertTrans.setDouble(4, newBalance);

                        int insertResult = psInsertTrans.executeUpdate();

                        if (insertResult == 1) {
                            con.commit();  
                            result = 1;
                        } else {
                            con.rollback();
                        }
                    } else {
                        con.rollback();
                    }
                } else {
                    System.out.println("Insufficient balance.");
                    con.rollback();
                }
            } else {
                System.out.println("Account not found or wrong ATM PIN.");
                con.rollback();
            }

        } catch (Exception e) {
            e.printStackTrace();
            try {
                if (con != null)
                    con.rollback();
            } catch (SQLException se) {
                se.printStackTrace();
            }
        } finally {
            try {
                if (rs != null) rs.close();
                if (psSelect != null) psSelect.close();
                if (psUpdate != null) psUpdate.close();
                if (psInsertTrans != null) psInsertTrans.close();
                if (con != null) con.setAutoCommit(true); // Reset auto-commit
                if (con != null) con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        return result;  
    }
}
