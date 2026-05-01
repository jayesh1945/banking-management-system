package BankingManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;
import java.util.logging.Logger;
import java.util.logging.Level;

public class BankingApp {
    private static final Logger logger = Logger.getLogger(BankingApp.class.getName());
    private static final String url ="jdbc:mysql://localhost:3306/banking_system";
    private static final String username = "root";
    private static final String password ="password";


    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        try{
            Class.forName("com.mysql.cj.jdbc.DriverManager");
        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        try{
            Connection connection = DriverManager.getConnection(url,username,password);
            Scanner sc = new Scanner(System.in);
            User user = new User(connection, sc);
            Accounts accounts = new Accounts(connection,sc);
            AccountManager accountManager = new AccountManager(connection,sc);

            String email;
            long account_number;

            while(true){
                System.out.println("---WELCOME TO BANKING SYSTEM---");
                System.out.println();
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Enter Your Choice: ");
                int choice1 = sc.nextInt();
                switch (choice1){
                    case 1:
                        user.register();
                        break;
                    case 2:
                        email = user.login();
                        if(email != null){
                            System.out.println();
                            System.out.println("User Logged In!");
                            if(!accounts.accountExist(email)){
                                System.out.println();
                                System.out.println("1. Open a new Bank Account");
                                System.out.println("2. Exit");
                                if(sc.nextInt() == 1){
                                    account_number = accounts.open_account(email);
                                    System.out.println("Account Created Successfully");
                                    System.out.println("Your Account Number is: "+ account_number);
                                }else{
                                    break;
                                }
                            }
                            account_number = accounts.getAccountNumber(email);
                            int choice2 =0;
                            while (choice2 != 5){
                                System.out.println();
                                System.out.println("1. Debit Money");
                                System.out.println("2. Credit Money");
                                System.out.println("3. Transfer Money");
                                System.out.println("4. Check Balance");
                                System.out.println("5. Log Out");
                                System.out.print("Enter your choice: ");
                                choice2 = sc.nextInt();
                                switch (choice2){
                                    case 1:
                                        accountManager.debit_money(account_number);
                                        break;
                                    case 2:
                                        accountManager.credit_money(account_number);
                                        break;
                                    case 3:
                                        accountManager.transfer_money(account_number);
                                        break;
                                    case 4:
                                        accountManager.getBalance(account_number);
                                        break;
                                    case 5:
                                        break;
                                    default:
                                        System.out.println("Enter valid Choice!!");
                                        break;
                                }

                            }
                        }
                        break;
                    case 3:
                        System.out.println("THANK YOU FOR USING BANKING SYSTEM!!!");
                        System.out.print("Exiting System");
                        for(int i = 0; i < 5; i++){
                            try {
                                Thread.sleep(500);
                            } catch (InterruptedException e) {
                                Thread.currentThread().interrupt();
                                logger.log(Level.WARNING, "Thread interrupted", e);
                            }
                            System.out.print(".");
                        }
                        System.out.println();
                        return;
                    default:
                        System.out.println("Enter Valid Choice");
                        break;
                }
            }

        }catch(SQLException e){
            logger.log(Level.SEVERE, "Application error (DB issue)", e);
            System.out.println("Unable to run application. Please check database connection.");
        }

    }
}
