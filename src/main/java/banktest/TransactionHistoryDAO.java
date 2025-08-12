package banktest;

import java.sql.*;
import java.util.*;

public class TransactionHistoryDAO {

    public static List<BankingBean> getTransactionsByUserId(int userId) {
        List<BankingBean> list = new ArrayList<>();
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getCon();

            String query = "SELECT th.transaction_id, th.account_id, th.transaction_type, th.amount, " +
                           "th.balance_before, th.balance_after, th.transaction_date, th.transaction_time " +
                           "FROM transaction_history th " +
                           "JOIN bank_accounts ba ON th.account_id = ba.account_id " +
                           "LEFT JOIN account_balance ab ON ba.account_id = ab.account_id " +
                           "WHERE ba.user_id = ? " +
                           "ORDER BY th.transaction_id DESC";

            ps = con.prepareStatement(query);
            ps.setInt(1, userId);
            rs = ps.executeQuery();

            while (rs.next()) {
                BankingBean bb = new BankingBean();
                bb.setTransactionId(rs.getInt("transaction_id"));
                bb.setAccountId(rs.getInt("account_id"));
                bb.setTransactionType(rs.getString("transaction_type"));
                bb.setAmount(rs.getDouble("amount"));
                bb.setPreviousBalance(rs.getDouble("balance_before"));  
                bb.setNewBalance(rs.getDouble("balance_after"));       
                bb.setDate(rs.getDate("transaction_date"));
                bb.setTime(rs.getTime("transaction_time"));            
                list.add(bb);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        return list;
    }
}
