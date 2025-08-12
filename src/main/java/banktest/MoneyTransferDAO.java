package banktest;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class MoneyTransferDAO {

    public static boolean transferMoney(int fromUserId, int toAccNumber, int pin, double amount) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getCon();
            con.setAutoCommit(false); 

            
            ps = con.prepareStatement("SELECT account_id FROM bank_accounts WHERE user_id = ?");
            ps.setInt(1, fromUserId);
            rs = ps.executeQuery();

            if (!rs.next()) {
                return false;  
            }

            int fromAccId = rs.getInt("account_id");
            rs.close();
            ps.close();

            
            ps = con.prepareStatement("SELECT atm_pin FROM bank_accounts WHERE account_id = ?");
            ps.setInt(1, fromAccId);
            rs = ps.executeQuery();

            if (!rs.next() || rs.getInt("atm_pin") != pin) {
                return false;  
            }
            rs.close();
            ps.close();

            
            ps = con.prepareStatement("SELECT account_id FROM bank_accounts WHERE account_number = ?");
            ps.setInt(1, toAccNumber);
            rs = ps.executeQuery();

            if (!rs.next()) {
                return false;  
            }

            int toAccId = rs.getInt("account_id");
            rs.close();
            ps.close();

            
            ps = con.prepareStatement("SELECT balance FROM account_balance WHERE account_id = ?");
            ps.setInt(1, fromAccId);
            rs = ps.executeQuery();

            if (!rs.next()) {
                return false; 
            }

            double fromBalance = rs.getDouble("balance");
            if (fromBalance < amount) {
                return false;  
            }
            double fromNewBalance = fromBalance - amount;
            rs.close();
            ps.close();

            
            ps = con.prepareStatement("UPDATE account_balance SET balance = ? WHERE account_id = ?");
            ps.setDouble(1, fromNewBalance);
            ps.setInt(2, fromAccId);
            ps.executeUpdate();
            ps.close();

            
            ps = con.prepareStatement("SELECT balance FROM account_balance WHERE account_id = ?");
            ps.setInt(1, toAccId);
            rs = ps.executeQuery();

            double toBalance = 0;
            if (rs.next()) {
                toBalance = rs.getDouble("balance");
            }
            rs.close();
            ps.close();

            double toNewBalance = toBalance + amount;

           
            ps = con.prepareStatement("UPDATE account_balance SET balance = ? WHERE account_id = ?");
            ps.setDouble(1, toNewBalance);
            ps.setInt(2, toAccId);
            ps.executeUpdate();
            ps.close();

            
            ps = con.prepareStatement(
                "INSERT INTO transaction_history " +
                "(transaction_id, account_id, transaction_type, amount, balance_before, balance_after, transaction_date, transaction_time) " +
                "VALUES (transaction_seq.NEXTVAL, ?, ?, ?, ?, ?, ?, ?)"
            );
            ps.setInt(1, fromAccId);
            ps.setString(2, "TRANSFER (DEBIT)");
            ps.setDouble(3, amount);
            ps.setDouble(4, fromBalance);
            ps.setDouble(5, fromNewBalance);
            ps.setDate(6, Date.valueOf(LocalDate.now()));
            ps.setString(7, LocalTime.now().toString().substring(0, 8));
            ps.executeUpdate();
            ps.close();

            
            ps = con.prepareStatement(
                "INSERT INTO transaction_history " +
                "(transaction_id, account_id, transaction_type, amount, balance_before, balance_after, transaction_date, transaction_time) " +
                "VALUES (transaction_seq.NEXTVAL, ?, ?, ?, ?, ?, ?, ?)"
            );
            ps.setInt(1, toAccId);
            ps.setString(2, "TRANSFER (CREDIT)");
            ps.setDouble(3, amount);
            ps.setDouble(4, toBalance);
            ps.setDouble(5, toNewBalance);
            ps.setDate(6, Date.valueOf(LocalDate.now()));
            ps.setString(7, LocalTime.now().toString().substring(0, 8));
            ps.executeUpdate();

            con.commit();
            return true;

        } catch (Exception e) {
            try {
                if (con != null) con.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
            return false;

        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
