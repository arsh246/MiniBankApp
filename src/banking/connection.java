package banking;

import java.sql.Connection;
import java.sql.DriverManager;

public class connection {
     static Connection con;

     public static Connection getConnection() {
         try {


             String jdbcDriver = "com.mysql.cj.jdbc.Driver";
             String jdbcUrl = "jdbc:mysql://localhost:3306/BANK";
             String user = "Practise";
             String password = "Password";

             Class.forName(jdbcDriver);
             con = DriverManager.getConnection(jdbcUrl,user,password);
         }catch(Exception e) {
             System.out.println("Connection failed;"+e.getMessage());
         }

         return con;


     }
}
