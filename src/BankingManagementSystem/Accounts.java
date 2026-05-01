package BankingManagementSystem;

import java.sql.*;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Accounts {
    private static final Logger logger = Logger.getLogger(Accounts.class.getName());
    private Connection connection;
    private Scanner sc;
    public Accounts(Connection connection, Scanner sc){
        this.connection = connection;
        this.sc = sc;
    }

    public long open_account(String email){
        if(!accountExist(email)){
            String acc_open_query ="INSERT INTO accounts(account_number,full_name, email, balance, security_pin) VALUES (?,?,?,?,?)";
            sc.nextLine();
            System.out.print("Enter Full Name: ");
            String full_name = sc.nextLine();
            System.out.print("Enter inital Balance: ");
            double init_balance = sc.nextDouble();
            sc.nextLine();
            System.out.print("Enter Security Pin (4 digit): ");
            String security_pin = sc.nextLine();
            try{
                long account_number = generateAccountNumber();
                PreparedStatement preparedStatement = connection.prepareStatement(acc_open_query);
                preparedStatement.setLong(1, account_number);
                preparedStatement.setString(2,full_name);
                preparedStatement.setString(3,email);
                preparedStatement.setDouble(4,init_balance);
                preparedStatement.setString(5,security_pin);
                int rowAffected = preparedStatement.executeUpdate();
                if(rowAffected>0){
                    return account_number;
                }else{
                    throw new RuntimeException("Account Creatin Failed!!!!");
                }
            }catch(SQLException e){
                logger.log(Level.SEVERE, "Error creating account", e);
                throw new RuntimeException("Account creation failed. Please try again.");
            }
        }
        throw new RuntimeException("Account for email Already exist!!!");
    }
    public long generateAccountNumber(){
        try{
            Statement stmt = connection.createStatement();
            ResultSet resultSet = stmt.executeQuery("SELECT account_number from accounts ORDER BY account_number DESC LIMIT 1");
            if(resultSet.next()){
                long Last_acc_number = resultSet.getLong("account_number");
                return Last_acc_number + 1;
            }else{
                return 1000100;
            }
        }catch (SQLException e){
            logger.log(Level.SEVERE, "Error generating account number", e);
        }
        return 1000100;
    }
    public long getAccountNumber(String email){
        String query = "SELECT account_number from accounts WHERE email = ?";
        try(PreparedStatement preparedStatement = connection.prepareStatement(query)){
            preparedStatement.setString(1,email);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getLong("account_number");
            }
        }catch (SQLException e){
            logger.log(Level.SEVERE, "Error fetching account number", e);
        }
        throw new RuntimeException("Account Does not Exist!!!");
    }
    public boolean accountExist(String email){
        String query = "SELECT * FROM accounts WHERE email = ?";
        try {

            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, email);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                return true;
            }else{
                return false;
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error checking account existence", e);
            throw new RuntimeException("Unable to verify account. Please try again.");
        }
    }
}
