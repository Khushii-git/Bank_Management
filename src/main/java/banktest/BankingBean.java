package banktest;

import java.io.Serializable;
import java.sql.*;

@SuppressWarnings("serial")
public class BankingBean implements Serializable {
    private String Full_name, Email, Username, Password, Confirm_pass, address, newPassword, conNewPassword;
    private String termsCon, accNameBank, bankName, accTypeBank, ifscCode;
    private long pincode, accNumBank, mobNo;
    private int userId,atmPin;
    
    
    private int transactionId;
    private int accountId;
    private String transactionType;
    private double amount;
    private double previousBalance;
    private double newBalance;
    private Date date;
    private Time time;


    public int getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}

	public int getAccountId() {
		return accountId;
	}

	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public double getPreviousBalance() {
		return previousBalance;
	}

	public void setPreviousBalance(double previousBalance) {
		this.previousBalance = previousBalance;
	}

	public double getNewBalance() {
		return newBalance;
	}

	public void setNewBalance(double newBalance) {
		this.newBalance = newBalance;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public Time getTime() {
		return time;
	}

	public void setTime(Time time) {
		this.time = time;
	}

	public int getAtmPin() {
		return atmPin;
	}

	public void setAtmPin(int atmPin) {
		this.atmPin = atmPin;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getTermsCon() {
        return termsCon;
    }

    public void setTermsCon(String termsCon) {
        this.termsCon = termsCon;
    }

    public String getAccNameBank() {
        return accNameBank;
    }

    public void setAccNameBank(String accNameBank) {
        this.accNameBank = accNameBank;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getAccTypeBank() {
        return accTypeBank;
    }

    public void setAccTypeBank(String accTypeBank) {
        this.accTypeBank = accTypeBank;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public long getAccNumBank() {
        return accNumBank;
    }

    public void setAccNumBank(long accNumBank) {
        this.accNumBank = accNumBank;
    }

    public long getMobNo() {
        return mobNo;
    }

    public void setMobNo(long mobNo) {
        this.mobNo = mobNo;
    }

    public BankingBean() {}

    public String getFull_name() {
        return Full_name;
    }

    public void setFull_name(String full_name) {
        Full_name = full_name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public long getPincode() {
        return pincode;
    }

    public void setPincode(long pincode) {
        this.pincode = pincode;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getUsername() {
        return Username;
    }

    public void setUsername(String username) {
        Username = username;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public String getConfirm_pass() {
        return Confirm_pass;
    }

    public void setConfirm_pass(String confirm_pass) {
        Confirm_pass = confirm_pass;
    }

    public String getConNewPassword() {
        return conNewPassword;
    }

    public void setConNewPassword(String conNewPassword) {
        this.conNewPassword = conNewPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }
}
