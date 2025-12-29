package banking;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Bank {
    public static void main(String[] args) {

        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String name;
        int passCode;
        int ch;

        while(true){
            System.out.println("\n===============================");
            System.out.println(" Welcome to InBank ");
            System.out.println("===============================");
            System.out.println("1) Create Account");
            System.out.println("2) Login Account");
            System.out.println("3) Exit");

            try{
                System.out.print("Enter your choice: ");
                ch = Integer.parseInt(br.readLine());
                switch(ch){
                case 1 -> {
                    System.out.print("Enter your user name: ");
                    name = br.readLine();
                    System.out.print("Enter your password: ");
                    passCode = Integer.parseInt(br.readLine());

                    if(BankManagement.createAccount(name,passCode)){
                        System.out.println("Account created successfully, you can now login;");
                    }
                }
                case 2 -> {
                    System.out.print("Enter your user name: ");
                    name = br.readLine();
                    System.out.print("Enter your password: ");
                    passCode= Integer.parseInt(br.readLine());

                    if(!BankManagement.loginAccount(name,passCode)){
                        System.out.println("Login Failed");
                    }
                }
                case 3 -> {
                    System.out.print("Exiting ");
                    System.exit(0);
                }
                default -> {
                    System.out.println("Invalid choice");
                }

                }
            }catch (Exception e){
                System.out.println("Invalid choice");
            }
        }
    }
}
