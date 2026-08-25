
package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.*;


public class SignupThree extends JFrame implements ActionListener{
    
    JRadioButton r1, r2, r3, r4;
    JCheckBox c1, c2, c3, c4, c5, c6, c7;
    JButton cancel, submit;
    String formno;
    
    SignupThree(String formno){
        
        this.formno = formno;
        
        setLayout(null);
        setSize(800,850);
        setVisible(true);
        setLocation(350,10);
        
        
        JLabel L1 = new JLabel("Page 3: Account Details");
        L1.setBounds(250, 30, 500, 50);
        L1.setFont(new Font("Raleway", Font.BOLD, 24));
        add(L1);
        
        JLabel acctype = new JLabel("Account Type");
        acctype.setBounds(80, 100, 300, 50);
        acctype.setFont(new Font("Raleway", Font.BOLD, 24));
        add(acctype);
        
        r1 = new JRadioButton("Saving Account");
        r1.setBackground(Color.white);
        r1.setBounds(90, 145, 150, 40);
        r1.setFont(new Font("Raleway", Font.BOLD, 16));
        add(r1);
        
        r2 = new JRadioButton("Fixed Deposite Account");
        r2.setBackground(Color.white);
        r2.setBounds(300, 145, 250, 40);
        r2.setFont(new Font("Raleway", Font.BOLD, 16));
        add(r2);
        
        r3 = new JRadioButton("Current Account");
        r3.setBackground(Color.white);
        r3.setBounds(90, 195, 150, 40);
        r3.setFont(new Font("Raleway", Font.BOLD, 16));
        add(r3);
        
        r4 = new JRadioButton("Recurring Deposit Account");
        r4.setBackground(Color.white);
        r4.setBounds(300, 195, 250, 40);
        r4.setFont(new Font("Raleway", Font.BOLD, 16));
        add(r4);
        
        JLabel card = new JLabel("Card Number:");
        card.setBounds(90, 290, 200, 40);
        card.setFont(new Font("Raleway", Font.BOLD, 24));
        add(card);
        
        JLabel cprecaution = new JLabel("Your 16 Digit Card Number");
        cprecaution.setBounds(90, 320, 300, 30);
        cprecaution.setFont(new Font("Raleway", Font.BOLD, 12));
        add(cprecaution);
        
        JLabel cnumber = new JLabel("XXXX-XXXX-XXXX-5473");
        cnumber.setBounds(300, 290, 300, 50);
        cnumber.setFont(new Font("Raleway", Font.BOLD, 24));
        add(cnumber);
        
        JLabel pin = new JLabel("PIN:");
        pin.setBounds(90, 370, 300, 50);
        pin.setFont(new Font("Raleway", Font.BOLD, 24));
        add(pin);
        
        JLabel pprecaution = new JLabel("Your 4 Digit Password");
        pprecaution.setBounds(90, 390, 300, 50);
        pprecaution.setFont(new Font("Raleway", Font.BOLD, 12));
        add(pprecaution);
        
        JLabel pnumber = new JLabel("XXXX");
        pnumber.setBounds(300, 370, 300, 50);
        pnumber.setFont(new Font("Raleway", Font.BOLD, 24));
        add(pnumber);
        
        JLabel Srequired = new JLabel("Services Required:");
        Srequired.setBounds(90, 470, 300, 50);
        Srequired.setFont(new Font("Raleway", Font.BOLD, 24));
        add(Srequired);
        
        c1 = new JCheckBox("ATM CARD");
        c1.setBounds(90, 520, 150, 40);
        c1.setFont(new Font("Ralewway", Font.BOLD, 16));
        c1.setBackground(Color.WHITE);
        add(c1);
        
        c2 = new JCheckBox("Internet Banking");
        c2.setBounds(300, 520, 150, 40);
        c2.setFont(new Font("Ralewway", Font.BOLD, 16));
        c2.setBackground(Color.WHITE);
        add(c2);
        
        c3 = new JCheckBox("Mobile Banking");
        c3.setBounds(90, 570, 150, 40);
        c3.setFont(new Font("Ralewway", Font.BOLD, 16));
        c3.setBackground(Color.WHITE);
        add(c3);
        
        c4 = new JCheckBox("EMAIL & SMS Alerts");
        c4.setBounds(300, 570, 200, 40);
        c4.setFont(new Font("Ralewway", Font.BOLD, 16));
        c4.setBackground(Color.WHITE);
        add(c4);
        
        c5 = new JCheckBox("Cheque Book");
        c5.setBounds(90, 620, 150, 40);
        c5.setFont(new Font("Ralewway", Font.BOLD, 16));
        c5.setBackground(Color.WHITE);
        add(c5);
        
        c6 = new JCheckBox("E-Statement");
        c6.setBounds(300, 620, 150, 40);
        c6.setFont(new Font("Ralewway", Font.BOLD, 16));
        c6.setBackground(Color.WHITE);
        add(c6);
        
        c7 = new JCheckBox("I hereby declares that the above entered details are correct to the best of my knowledge");
        c7.setBounds(30,680, 700, 40);
        c7.setFont(new Font("Ralewway", Font.BOLD, 16));
        c7.setBackground(Color.WHITE);
        add(c7);
        
        cancel = new JButton("Cancel");
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.white);
        cancel.setFont(new Font("Raleway", Font.BOLD, 18));
        cancel.addActionListener(this);
        cancel.setBounds(150, 730, 150, 40);
        add(cancel);
        
        submit = new JButton("Submit");
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.white);
        submit.setFont(new Font("Raleway", Font.BOLD, 18));
        submit.addActionListener(this);
        submit.setBounds(390, 730, 150, 40);
        add(submit);
        
        
        getContentPane().setBackground(Color.white);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        
    }
    
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == submit){
            String accType = "";
            if(r1.isSelected()){
                accType = "Savings Account";
            }else if(r2.isSelected()){
                accType = "Fixed Deposite Acount";
            }else if(r3.isSelected()){
                accType = "Current Account";
            }
            else if(r4.isSelected()){
                accType = "Recurring Deposite Account";
            }
            
            String facility = "";
            if(c1.isSelected()){
                facility = facility + "ATM CARD";
            }else if(c2.isSelected()){
                facility = facility + "Internet Banking";
            }else if(c3.isSelected()){
                facility = facility + "Mobile Banking";
            }else if(c4.isSelected()){
                facility = facility + "EMAIL & SMS Alerts";
            }else if(c5.isSelected()){
                facility = facility + "Checque Book";
            }else if(c6.isSelected()){
                facility = facility + "E-Statement";
            }
            
            Random random = new Random();
            String cardnumber = "" + Math.abs((random.nextLong() % 90000000L) + 5078695300000000L);
            
            String pinnumber = "" + Math.abs((random.nextLong() % 9000L) + 1000L);
            
            try{
                if(accType.equals("")){
                    JOptionPane.showMessageDialog(null, "Account type is required");
                }else if(facility.equals("")){
                    JOptionPane.showMessageDialog(null, "Abe kuch toh service lee...");
                }
                Conn c = new Conn();
                String query1 = "insert into signupThree values('"+formno+"', '"+accType+"', '"+cardnumber+"', '"+pinnumber+"', '"+facility+"')";
                String query2 = "insert into login values('"+formno+"', '"+cardnumber+"', '"+pinnumber+"')";
                c.s.executeUpdate(query1);
                c.s.executeUpdate(query2);
                
                
                JOptionPane.showMessageDialog(null, "Card No:" + cardnumber + "\nPin:" + pinnumber);
            }catch(Exception ae){
                System.out.println(ae);
            }
        }else if(e.getSource() == cancel){
            setVisible(false);
            new Login().setVisible(true);
        }

    }
    
    public static void main(String [] args){
        new SignupThree("");
    }
}