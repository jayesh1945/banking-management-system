package BankingManagementSystem;

import javax.xml.transform.Result;
import java.sql.*;
import java.util.Scanner;
import java.util.logging.Logger;
import java.util.logging.Level;


public class AccountManager {
    private static final Logger logger = Logger.getLogger(AccountManager.class.getName());
    private Connection connection;
    private Scanner sc;
    AccountManager(Connection connection, Scanner sc){
        this.connection = connection;
        this.sc = sc;
    }

    public void credit_money(long account_number) throws SQLException{
        sc.nextLine();
        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter Security Pin: ");
        String security_pin = sc.nextLine();

        try{
            connection.setAutoCommit(false);
            if(account_number !=0){
                PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM accounts WHERE account_number = ? AND security_pin = ?");
                preparedStatement.setLong(1, account_number);
                preparedStatement.setString(2,security_pin);
                ResultSet resultSet = preparedStatement.executeQuery();

                if(resultSet.next()){
                    String credit_query = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
                    PreparedStatement preparedStatement1 = connection.prepareStatement(credit_query);
                    preparedStatement1.setDouble(1,amount);
                    preparedStatement1.setLong(2, account_number);
                    int rowaffected = preparedStatement1.executeUpdate();
                    if(rowaffected >0){
                        System.out.println("Rs."+ amount+" credited Successfully");
                        connection.commit();
                        connection.setAutoCommit(true);
                        return;
                    }else {
                        System.out.println("Transaction Failed!");
                        connection.rollback();
                        connection.setAutoCommit(true);
                    }
                }else{
                    System.out.println("Invalid Security Pin!!!!");
                }
            }
        } catch (SQLException e){
            try {
                connection.rollback();
            } catch (SQLException ex) {
                logger.log(Level.SEVERE, "Rollback failed during credit operation", ex);
            }
            logger.log(Level.SEVERE, "Error while crediting money", e);
            System.out.println("Transaction Failed. Please Try Again!!!");
        }
        connection.setAutoCommit(true);
    }
    public void debit_money(long account_number) throws SQLException{
        sc.nextLine();
        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter Security Pin: ");
        String security_pin = sc.nextLine();
        try{
            connection.setAutoCommit(false);
            if(account_number!=0){
                PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM accounts WHERE account_number = ? AND security_pin = ?");
                preparedStatement.setLong(1,account_number);
                preparedStatement.setString(2, security_pin);
                ResultSet resultSet = preparedStatement.executeQuery();

                if(resultSet.next()){
                    double current_balance = resultSet.getDouble("balance");
                    if(amount<= current_balance){
                        String debit_query = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
                        PreparedStatement preparedStatement1 = connection.prepareStatement(debit_query);
                        preparedStatement1.setDouble(1, amount);
                        preparedStatement1.setLong(2, account_number);
                        int rowaffected = preparedStatement1.executeUpdate();
                        if(rowaffected>0){
                            System.out.println("Rs."+ amount+ "Debited Successfully");
                            connection.commit();
                        }else{
                            System.out.println("Transaction Failed");
                            connection.rollback();
                        }
                        connection.setAutoCommit(true);
                        return;
                    }else {
                        System.out.println("Insufficient Balance!");
                    }
                }else{
                    System.out.println("Invalid Pin!");
                }
            }
        }catch (SQLException e){
            try {
                connection.rollback();
            } catch (SQLException ex) {
                logger.log(Level.SEVERE, "Rollback failed", ex);
            }
            logger.log(Level.SEVERE, "Error while debiting money", e);
            System.out.println("Transaction Failed. Please Try Again!!!");
        }
        connection.setAutoCommit(true);
    }

    public void transfer_money(long sender_account_number) throws SQLException{
        sc.nextLine();
        System.out.print("Enter Receiver Account Number: ");
        long receiver_acc_number = sc.nextLong();
        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter Security pin: ");
        String security_pin = sc.nextLine();
        try {
            connection.setAutoCommit(false);
            if(sender_account_number!=0 && receiver_acc_number != 0){
                PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM accounts WHERE account_number = ? AND security_pin = ?");
                preparedStatement.setLong(1, sender_account_number);
                preparedStatement.setString(2,security_pin);
                ResultSet resultSet = preparedStatement.executeQuery();

                if(resultSet.next()){
                    double current_balance = resultSet.getDouble("balance");
                    if(amount <= current_balance){
                        String debit_query = " UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
                        String credit_query = " UPDATE accounts SET balance = balance + ? WHERE account_number = ?";

                        PreparedStatement creditPrepStmt = connection.prepareStatement(credit_query);
                        PreparedStatement debitPrepStmt = connection.prepareStatement(debit_query);

                        creditPrepStmt.setDouble(1, amount);
                        creditPrepStmt.setLong(2, receiver_acc_number);

                        debitPrepStmt.setDouble(1,amount);
                        debitPrepStmt.setLong(2, sender_account_number);

                        int rowAffectedDebit  = debitPrepStmt.executeUpdate();
                        int rowAffectedCredit = creditPrepStmt.executeUpdate();

                        if(rowAffectedCredit >0 && rowAffectedDebit>0){
                            System.out.println("Transaction Successful!");
                            System.out.println("Rs."+ amount+ " Transferred Successfully!!!");
                            connection.commit();
                            connection.setAutoCommit(true);
                            return;
                        }else{
                            System.out.println("Transaction Failed!!!");
                            connection.rollback();
                            connection.setAutoCommit(true);
                        }
                    }else {
                        System.out.println("Insufficient Balance!");
                    }
                }

            }else{
                System.out.println("Invalid Security Pin!!");
            }
        }catch (SQLException e){
            try {
                connection.rollback();
            } catch (SQLException ex) {
                logger.log(Level.SEVERE, "Rollback failed during transfer operation", ex);
            }
            logger.log(Level.SEVERE, "Error while transferring money", e);
            System.out.println("Transaction Failed. Please Try Again!!!");
        }
        connection.setAutoCommit(true);
    }
    public void getBalance(long account_number){
        sc.nextLine();
        System.out.print("Enter Security Pin: ");
        String security_pin = sc.nextLine();
        try{
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT balance from accounts WHERE account_number = ? AND security_pin = ?");
            preparedStatement.setLong(1, account_number);
            preparedStatement.setString(2, security_pin);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                double balance = resultSet.getDouble("balance");
                System.out.println("Balance: "+ balance);
            }else {
                System.out.println("Invalid Pin");
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error while fetching balance", e);
            System.out.println("Unable to fetch balance right now. Please try again.");
        }
    }
}
