package flightmanagementsystem;


import java.sql.*;

public class Conn {
    
    Connection c;
    Statement s;
  
    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql:///flightmanagementsystem","root","jaggu");
            s = c.createStatement();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
