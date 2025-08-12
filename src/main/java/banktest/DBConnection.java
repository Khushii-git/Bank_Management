package banktest;
import java.sql.*;
public class DBConnection {
	 private static final String URL = DBInfo.dbUrl;
	    private static final String USERNAME = DBInfo.uName;
	    private static final String PASSWORD = DBInfo.pWord;

	    private DBConnection() {} 

	    static {
	        try {
	            Class.forName("oracle.jdbc.driver.OracleDriver");
	        } catch (ClassNotFoundException e) {
	            e.printStackTrace();
	        }
	    }

	    public static Connection getCon() {
	        try {
	            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return null;
	        }
	    }
}
