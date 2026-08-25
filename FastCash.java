package bank.management.system;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;
import java.sql.*;
import java.util.Date;


public class FastCash extends JFrame implements ActionListener{
    
    JButton rs100, rs500, rs1000, rs2000, rs5000, rs10000, back;
    String cardnumber;
    
    FastCash(String cardnumber){
        
        this.cardnumber = cardnumber;
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);
        
        JLabel select = new JLabel("Select the ammount you want to withdraw");
        select.setBackground(Color.BLACK);
        select.setForeground(Color.WHITE);
        select.setBounds(180, 300, 400, 40);
        select.setFont(new Font("Raleway", Font.BOLD, 16));
        image.add(select);
        
        rs100 = new JButton("Rs 100");
        rs100.setForeground(Color.black);
        rs100.setFont(new Font("Raleway", Font.BOLD, 14));
        rs100.setBounds(170, 415, 150, 30);
        rs100.setFocusable(false);
        rs100.addActionListener(this);
        image.add(rs100);
        
        rs500 = new JButton("Rs 500");
        rs500.setForeground(Color.black);
        rs500.setFont(new Font("Raleway", Font.BOLD, 14));
        rs500.setBounds(170, 450, 150, 30);
        rs500.setFocusable(false);
        rs500.addActionListener(this);
        image.add(rs500);
        
        rs1000 = new JButton("Rs 1000");
        rs1000.setForeground(Color.black);
        rs1000.setFont(new Font("Raleway", Font.BOLD, 14));
        rs1000.setBounds(170, 485, 150, 30);
        rs1000.setFocusable(false);
        rs1000.addActionListener(this);
        image.add(rs1000);
        
        rs2000 = new JButton("Rs 2000");
        rs2000.setForeground(Color.black);
        rs2000.setFont(new Font("Raleway", Font.BOLD, 14));
        rs2000.setBounds(350, 415, 150, 30);
        rs2000.setFocusable(false);
        rs2000.addActionListener(this);
        image.add(rs2000);
        
        rs5000 = new JButton("Rs 5000");
        rs5000.setForeground(Color.black);
        rs5000.setFont(new Font("Raleway", Font.BOLD, 14));
        rs5000.setBounds(350, 450, 150, 30);
        rs5000.setFocusable(false);
        rs5000.addActionListener(this);
        image.add(rs5000);
        
        rs10000 = new JButton("Rs 10000");
        rs10000.setForeground(Color.black);
        rs10000.setFont(new Font("Raleway", Font.BOLD, 14));
        rs10000.setBounds(350, 485, 150, 30);
        rs10000.setFocusable(false);
        rs10000.addActionListener(this);
        image.add(rs10000);
        
        back = new JButton("Back");
        back.setForeground(Color.black);
        back.setFont(new Font("Raleway", Font.BOLD, 14));
        back.setBounds(350, 520, 150, 30);
        back.setFocusable(false);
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
        if(e.getSource() == back){
            setVisible(false);
            new Transaction(cardnumber).setVisible(true);
        }else {
            String ammount = ((JButton)e.getSource()).getText().substring(3);
            Conn c = new Conn();
            try{
                ResultSet rs = c.s.executeQuery("select * from bank where card_no = '"+cardnumber+"'");
                int balance = 0;
                while(rs.next()){
                    if(rs.getString("type").equals("Deposit")){
                        balance += Integer.parseInt(rs.getString("ammount"));
                    }else{
                        balance -= Integer.parseInt(rs.getString("ammount"));
                    }
                }
                
                if(e.getSource() != back && balance < Integer.parseInt(ammount)){
                    JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    return;
                }
                
                else{
                    Date date = new Date();
                    String query = "insert into bank values('"+cardnumber+"', '"+date+"', 'withdrawl', '"+ammount+"')";
                    c.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null, "Rs " + ammount + " Debited Sucessfully");
                }
                
                setVisible(false);
                new Transaction(cardnumber).setVisible(true);
            }catch(Exception r){
                System.out.println(r);
            }
        }
    }
    
    public static void main(String [] args){
        new FastCash("");
    }
}
