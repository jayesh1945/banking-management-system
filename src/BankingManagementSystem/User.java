package BankingManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Period;
import java.util.Scanner;
import java.util.logging.Logger;
import java.util.logging.Level;

public class User {
    private static final Logger logger = Logger.getLogger(User.class.getName());
    private Connection connection;
    private Scanner sc;

    public User(Connection connection, Scanner sc){
        this.connection = connection;
        this.sc = sc;
    }

    public void register(){
        sc.nextLine();
        System.out.print("Full Name: ");
        String full_name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();
        if(user_exist(email)){
            System.out.println("User Already exist for this Email Address!!!");
            return;
        }

        String register_query ="INSERT INTO users(full_name, email, password) VALUES(?,?,?)";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(register_query);
            preparedStatement.setString(1,full_name);
            preparedStatement.setString(2, email);
            preparedStatement.setString(3, password);
            int rowAffected = preparedStatement.executeUpdate();
            if(rowAffected>0){
                System.out.println("Registration Successfull!!!");
            }else{
                System.out.println("Registration Failed!!!");
            }
        }catch (SQLException e){
            logger.log(Level.SEVERE, "Error during user registration", e);
            System.out.println("Registration failed. Please try again.");
        }
    }

    public String login(){
        sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();
        String login_query ="SELECT * FROM users where email = ? and password = ?";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(login_query);
            preparedStatement.setString(1, email);
            preparedStatement.setString(2, password);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                return email;
            }else {
                System.out.println("User login Fail wrong password or Email");
                return null;
            }
        }catch (SQLException e){
            logger.log(Level.SEVERE, "Error during user login", e);
            System.out.println("Login failed. Please try again.");
        }
        return null;
    }

    public boolean user_exist(String email){
        String query = "select * FROM users WHERE email = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1,email);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                return true;
            }else return false;
        } catch (SQLException e){
            logger.log(Level.SEVERE, "Error checking user existence", e);
            return false;
        }

    }
}
