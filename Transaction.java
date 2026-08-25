package bank.management.system;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class Transaction extends JFrame implements ActionListener{
    
    JButton deposit, fastcash, pinchange, cashwithdrawl, ministatement, balanceenquiry, exit;
    String cardnumber;
    
    Transaction(String cardnumber){
        
        this.cardnumber = cardnumber;
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);
        
        JLabel select = new JLabel("Please Select your Transaction");
        select.setBackground(Color.BLACK);
        select.setForeground(Color.WHITE);
        select.setBounds(190, 300, 300, 40);
        select.setFont(new Font("Raleway", Font.BOLD, 20));
        image.add(select);
        
        deposit = new JButton("Deposit");
        deposit.setForeground(Color.black);
        deposit.setFont(new Font("Raleway", Font.BOLD, 14));
        deposit.setBounds(170, 415, 150, 30);
        deposit.setFocusable(false);
        deposit.addActionListener(this);
        image.add(deposit);
        
        fastcash = new JButton("Fast Cash");
        fastcash.setForeground(Color.black);
        fastcash.setFont(new Font("Raleway", Font.BOLD, 14));
        fastcash.setBounds(170, 450, 150, 30);
        fastcash.setFocusable(false);
        fastcash.addActionListener(this);
        image.add(fastcash);
        
        pinchange = new JButton("Pin Change");
        pinchange.setForeground(Color.black);
        pinchange.setFont(new Font("Raleway", Font.BOLD, 14));
        pinchange.setBounds(170, 485, 150, 30);
        pinchange.setFocusable(false);
        pinchange.addActionListener(this);
        image.add(pinchange);
        
        cashwithdrawl = new JButton("Cash Withdrawl");
        cashwithdrawl.setForeground(Color.black);
        cashwithdrawl.setFont(new Font("Raleway", Font.BOLD, 14));
        cashwithdrawl.setBounds(350, 415, 150, 30);
        cashwithdrawl.setFocusable(false);
        cashwithdrawl.addActionListener(this);
        image.add(cashwithdrawl);
        
        ministatement = new JButton("Mini Statement");
        ministatement.setForeground(Color.black);
        ministatement.setFont(new Font("Raleway", Font.BOLD, 14));
        ministatement.setBounds(350, 450, 150, 30);
        ministatement.setFocusable(false);
        ministatement.addActionListener(this);
        image.add(ministatement);
        
        balanceenquiry = new JButton("Balance Enquiry");
        balanceenquiry.setForeground(Color.black);
        balanceenquiry.setFont(new Font("Raleway", Font.BOLD, 14));
        balanceenquiry.setBounds(350, 485, 150, 30);
        balanceenquiry.setFocusable(false);
        balanceenquiry.addActionListener(this);
        image.add(balanceenquiry);
        
        exit = new JButton("Exit");
        exit.setForeground(Color.black);
        exit.setFont(new Font("Raleway", Font.BOLD, 14));
        exit.setBounds(350, 520, 150, 30);
        exit.setFocusable(false);
        exit.addActionListener(this);
        image.add(exit);
        
        
        
        
        setSize(900,900);
        setLocation(300 ,0);
        setLayout(null);
        setUndecorated(true);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == exit){
            System.exit(0);
        }else if(e.getSource() == deposit){
            setVisible(false);
            new Deposit(cardnumber).setVisible(true);
        }else if(e.getSource() == cashwithdrawl){
            setVisible(false);
            new Withdraw(cardnumber).setVisible(true);
        }else if(e.getSource() == fastcash){
            setVisible(false);
            new FastCash(cardnumber).setVisible(true);
        }
    }
    
    public static void main(String [] args){
        new Transaction("");
    }
}
