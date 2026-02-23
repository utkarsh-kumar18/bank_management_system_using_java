package bank.management.system;

import java.sql.*;

public class Cone {
    
    Connection c;
    Statement s;
    public Cone() {
        try {
            c = DriverManager.getConnection("jdbc:mysql:///bankingmanagementsystem", "root", "Utkarsh@18");
            s = c.createStatement();
        
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    
}
