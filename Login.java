package bank.management.system;
import java.sql.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame implements ActionListener{
    
    JButton login, Signup, clean;
    JTextField cardTextField;
    JPasswordField pinTextField;
    Login(){
        setSize(800, 480);
        setTitle("Automated Teller Machine");
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT );
        ImageIcon i3 = new ImageIcon(i2);
        JLabel label = new JLabel(i3);
        label.setBounds(70, 10, 100, 100);
        add(label);
        
        JLabel text = new JLabel("Welcome to ATM");
        text.setFont(new Font("Osward", Font.BOLD, 38));
        text.setBounds(200, 40, 400, 40);
        add(text);
        
        JLabel cardno = new JLabel("Card No:");
        cardno.setFont(new Font("Raleway", Font.BOLD, 28));
        cardno.setBounds(120, 150, 200, 30);
        add(cardno);
        
        cardTextField = new JTextField();
        cardTextField.setBounds(300, 150, 230, 30);
        cardTextField.setFont(new Font("Arial", Font.BOLD, 14));
        add(cardTextField);
        
        JLabel pin = new JLabel("Pin:");
        pin.setFont(new Font("Raleway", Font.BOLD, 28));
        pin.setBounds(120, 220, 200, 30);
        add(pin);
        
        pinTextField = new JPasswordField();
        pinTextField.setBounds(300, 220, 230, 30);
        pinTextField.setFont(new Font("Arial", Font.BOLD, 14));
        add(pinTextField);
        
        login = new JButton("Sign in");
        login.setBounds(300, 300, 100, 30);
        login.setFocusable(false);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.white);
        login.addActionListener(this);
        add(login);
        
        clean = new JButton("clear");
        clean.setBounds(430, 300, 100, 30);
        clean.setFocusable(false);
        clean.setBackground(Color.BLACK);
        clean.setForeground(Color.white);
        clean.addActionListener(this);
        add(clean);
        
        Signup = new JButton("Sign up");
        Signup.setBounds(300, 350, 230, 30);
        Signup.setFocusable(false);
        Signup.setBackground(Color.BLACK);
        Signup.setForeground(Color.white);
        Signup.addActionListener(this);
        add(Signup);
        
        getContentPane().setBackground(Color.white);
        setLocation(350, 200);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == login){
            String cardnumber = cardTextField.getText();
            String pinnumber = pinTextField.getText();
            Conn c = new Conn();
            String query = "select * from login where card_no = '"+cardnumber+"' and pin = '"+pinnumber+"'";
            try{
                ResultSet rs = c.s.executeQuery(query);
                if(rs.next()){
                    setVisible(false);
                    new Transaction(cardnumber).setVisible(true);
                }else{
                    JOptionPane.showMessageDialog(null, "Card no. with this Pin does not exist.");
                }
            }catch(Exception e){
                System.out.println(e);
            }
        }
        
         if (ae.getSource() == Signup){
            setVisible(false);
            new SignupOne().setVisible(true);
        }
         
          if (ae.getSource() == clean){
            cardTextField.setText("");
            pinTextField.setText("");
        }
    }
    public static void main(String[] args){
        new Login();
    }
}