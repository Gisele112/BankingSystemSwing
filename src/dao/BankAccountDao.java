/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.BankAccount;

/**
 *
 * @author User
 */
public class BankAccountDao {
      // JDBC Properties
    private String jdbcUrl ="jdbc:postgresql://localhost:5432/bankAccount";
    private String dbUsername = "postgres";
    private String dbPassword = "12345";
    
    //Create operation
     public Integer createBankAccount(BankAccount accountObj){
        // step 0: surround with try and catch
        try{
            // step create / establis connection
            Connection con = DriverManager.getConnection(jdbcUrl, dbUsername , dbPassword);
            // prepare statement
            String sql = "INSERT INTO bank_account (account_name, account_number, account_type ,amount)" + " VALUES(?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, accountObj.getAccountName());
            pst.setString(2, accountObj.getAccountNumber());
            pst.setString(3 , accountObj.getAccountType());
            pst.setDouble(4, accountObj.getAmount());
            // execute the statement
            int rowsAffected = pst.executeUpdate();
            // close connection
            con.close();
            return rowsAffected;
            
        }catch(Exception ex){
            ex.printStackTrace();
            return 0;
        }
        
    }
    
     public BankAccount findBankAccountByNumber(String accountNumber) {
    BankAccount account = null;
    try{ Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPassword);
        String sql = "SELECT * FROM bank_account WHERE account_number = ?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, accountNumber);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            account = new BankAccount();
            account.setAccountNumber(rs.getString("account_number"));
            account.setAccountName(rs.getString("account_name"));
            account.setAccountType(rs.getString("account_type"));
            account.setAmount(rs.getDouble("amount"));
        }

        rs.close();
        pst.close();
        con.close();
    } catch (Exception ex) {
        ex.printStackTrace();
    }
    return account; // null if not found
}

  public int updateBankAccount(BankAccount account) {
    int result = 0;
    try {Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPassword);
        String sql = "UPDATE bank_account SET account_name = ?, account_type = ?, amount = ? WHERE account_number = ?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, account.getAccountName());
        pst.setString(2, account.getAccountType());
        pst.setDouble(3, account.getAmount());
        pst.setString(4, account.getAccountNumber());
        result = pst.executeUpdate(); // returns number of rows updated

        pst.close();
        con.close();
    } catch (Exception ex) {
        ex.printStackTrace();
    }
    return result;
}

}
