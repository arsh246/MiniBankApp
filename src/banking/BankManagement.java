package banking;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.*;

public class BankManagement {

    private static final int NULL = 0;
    static Connection conn = connection.getConnection();

    //create account
    public static boolean createAccount(String name, int passCode){
        if(name.isEmpty() || passCode == NULL){
            System.out.println("All fields are required");
            return false;
        }
        try{
            String sql = "INSERT INTO customer(cname, balance, pass_code) VALUES (?, 1000, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1,name);
            ps.setInt(2,passCode);

            int rows = ps.executeUpdate();
            if (rows==1){
                System.out.println("Account created successfully");
                return true;

            }
        }catch(SQLIntegrityConstraintViolationException e){
            System.out.println("Account with username already exists");
         }catch(Exception e){
        e.printStackTrace();}
        return false;
    }

    //Login account
    public static boolean loginAccount(String name, int passCode) {
        if (name.isEmpty() || passCode == NULL) {
            System.out.println("All fields are required");
            return false;
        }
        try {
            String sql = "SELECT * FROM customer WHERE cname = ? AND pass_code = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, passCode);
            ResultSet rs = ps.executeQuery();

            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

            if (rs.next()) {
                int senderAc = rs.getInt("ac_no");
                int ch;

                while (true) {
                    System.out.println("\n Hello, " + rs.getString("cname") + ": What do you like to do?");
                    System.out.print("1) Transfer Money: ");
                    System.out.print("2) View Balance: ");
                    System.out.print("3) Logout: ");
                    System.out.print(" Enter choice: ");
                    ch = Integer.parseInt(br.readLine());
                    if (ch == 1) {
                        System.out.println("Enter account number");
                        int receiverAc = Integer.parseInt(br.readLine());
                        System.out.println("Enter amount");
                        int amt = Integer.parseInt(br.readLine());
                        if (transferMoney(senderAc, receiverAc, amt)) {
                            System.out.println("Transfer successful");
                        } else {
                            System.out.println("Transfer failed");
                        }
                    } else if (ch == 2) {
                        getBalance(senderAc);
                    } else if (ch == 3) {
                        System.out.println("Logout successful");
                        break;
                    } else {
                        System.out.println("Wrong choice");
                    }
                }
                return true;
            } else {
                System.out.println("Invalid username or password");
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    //GetBalance
    public static void getBalance(int accNo){
        try{
            String sql = "SELECT * FROM customer WHERE ac_no = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, accNo);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n-------------------------------------------------");
            System.out.printf("%12s %15s %10s\n", "Account No", "Customer Name", "Balance");

            while(rs.next()){
                System.out.printf("%12d %15s %10d.00\n",
                        rs.getInt("ac_no"),
                        rs.getString("cname"),
                        rs.getInt("balance"));
            }
            System.out.println("-------------------------------------------------");
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    //Transfer Money
    public static boolean transferMoney(int sender_ac, int receiver_ac, int amount){
        if(receiver_ac == NULL || amount == NULL){
            System.out.println("All fields are required");
            return false;
        }

        try{
            conn.setAutoCommit(false);
            String checkBalance = "SELECT balance FROM customer WHERE ac_no = ?";

            PreparedStatement ps = conn.prepareStatement(checkBalance);
            ps.setInt(1,sender_ac);
            ResultSet rs = ps.executeQuery();

            if (rs.next()&& rs.getInt("balance")<amount){
                System.out.println("You can't transfer more money, insufficient balance");
                return false;
            }

            String Debit = "UPDATE customer SET balance = balance - ? WHERE ac_no = ?";
            PreparedStatement psDebit = conn.prepareStatement(Debit);
            psDebit.setInt(1, amount);
            psDebit.setInt(2,sender_ac);
            psDebit.executeUpdate();

            String Credit = "UPDATE customer SET balance = balance + ? WHERE ac_no = ?";
            PreparedStatement psCredit = conn.prepareStatement(Credit);
            psCredit.setInt(1, amount);
            psCredit.setInt(2,receiver_ac);
            psCredit.executeUpdate();

            conn.commit();
            return true;
        }catch(Exception e){
            try {
                conn.rollback();
            } catch (SQLException e1) {
                e1.printStackTrace();
            }
            e.printStackTrace();
        }
        return false;
    }


}
