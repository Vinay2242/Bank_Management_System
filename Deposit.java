package bank.management.system;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import javax.swing.*;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;
import java.util.*;


public class Deposit extends JFrame implements ActionListener{
    
    JTextField amount;
    JButton deposit, back;
    String cardnumber;
    
    Deposit(String cardnumber){
        
        this.cardnumber = cardnumber;
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);
        
        JLabel select = new JLabel("Enter the amount you want to deposit");
        select.setBackground(Color.BLACK);
        select.setForeground(Color.WHITE);
        select.setBounds(190, 300, 290, 40);
        select.setFont(new Font("Raleway", Font.BOLD, 16));
        image.add(select);
        
        amount = new JTextField();
        amount.setBounds(190, 360, 300, 25);
        amount.setFont(new Font("Raleway", Font.BOLD, 18));
        image.add(amount);
        
        deposit = new JButton("Deposit");
        deposit.setBounds(350, 485, 120, 25);
        deposit.setFont(new Font("Raleway", Font.BOLD, 18));
        deposit.addActionListener(this);
        image.add(deposit);
        
        back = new JButton("Back");
        back.setBounds(350, 515, 120, 25);
        back.setFont(new Font("Raleway", Font.BOLD, 18));
        back.addActionListener(this);
        image.add(back);
        
        
        setSize(900,900);
        setLocation(300 ,0);
        setLayout(null);
        setUndecorated(true);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == deposit){
           String ammount = amount.getText();
           Date date = new Date();
           if(ammount.equals("")){
               JOptionPane.showMessageDialog(null, "Please Enter the ammount");
           }else{
               try{
                   Conn c = new Conn();
                    String querry = "insert into bank value('"+cardnumber+"', '"+date+"', 'Deposit', '"+ammount+"')";
                    c.s.executeUpdate(querry);
                    
                    JOptionPane.showMessageDialog(null, "Rs " +ammount+ " Successfully deposited in your account");
                    setVisible(false);
                    new Transaction(cardnumber).setVisible(true);
               }catch(Exception ae){
                   System.out.println(ae);
               }
           }
        }else if(e.getSource() == back){
            setVisible(false);
            new Transaction(cardnumber).setVisible(true);
    }
    }
    public static void main(String [] args){
        new Deposit("");
    }
}
