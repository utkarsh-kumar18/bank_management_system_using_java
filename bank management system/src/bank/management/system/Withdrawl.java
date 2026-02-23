package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class Withdrawl extends JFrame implements ActionListener {
    
    JTextField money;
    JButton withdraw, back;
    String pinnumber;
    
    Withdrawl(String pinnumber) {
        
        this.pinnumber = pinnumber;
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 770);
        add(image);
        
        JLabel text = new JLabel("Enter the amount you want to Withdraw");
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD, 16));
        text.setBounds(170, 230, 700, 20);
        image.add(text);
        
        money = new JTextField();
        money.setFont(new Font("Raleway", Font.BOLD, 22));
        money.setBounds(170, 270, 320, 25);
        image.add(money);
        
        withdraw = new JButton("Withdraw");
        withdraw.setBounds(355, 420, 150, 30);
        withdraw.addActionListener(this);
        image.add(withdraw);
        
        back = new JButton("Back");
        back.setBounds(355, 455, 150, 30);
        back.addActionListener(this);
        image.add(back);
        
        setSize(900, 900);
        setLocation(300,0);
        setUndecorated(true);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        
        try {
            String amount = money.getText();
            Date date = new Date();
            if(ae.getSource() == withdraw )
            {
                if(money.getText().equals(""))
                {
                    JOptionPane.showMessageDialog(null, "Please enter the amount you want to Withdraw");
                }
                else
                {
                    Cone c = new Cone();
                    ResultSet rs = c.s.executeQuery("Select * from bank where pin = '"+pinnumber+"'");
                    int balance = 0;
                    while(rs.next()) {
                        if (rs.getString("type").equals("Deposit")) {
                            balance += Integer.parseInt(rs.getString("amount"));
                        } else {
                            balance -= Integer.parseInt(rs.getString("amount"));
                        }
                    }
                    
                    if (balance < Integer.parseInt(amount)) {
                        JOptionPane.showMessageDialog(null, "Insuffient Balance");
                        return;
                    }
                    
                    String query = "insert into bank values('"+pinnumber+"', '"+date+"', 'Withdrawl', '"+amount+"')";
                    c.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null, "Rs "+ amount + " Withdrawl Successfully");
                
                    setVisible(false);
                    new Transactions(pinnumber).setVisible(true);
                }
                
            } else if (ae.getSource() == back) {
                setVisible(false);
                new Transactions(pinnumber).setVisible(true);
                }
        } catch (Exception e) {
            System.out.println(e);
        }
    } 

    public static void main(String args[]) {
        new Withdrawl("");
    
    }
}