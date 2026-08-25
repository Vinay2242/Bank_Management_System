package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;


public class SignupOne extends JFrame implements ActionListener{
    long Random;
    JTextField namee, fnamee, CITY, PCODE, STATE, Eaddress, address;
    JRadioButton male, female, other, married, unmarried;
    JButton next;
    JDateChooser dob;
    ButtonGroup gendergroup, Mstatusgroup;
            
    SignupOne(){
        
        setLayout(null);
        setSize(800, 850);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.white);
        
        Random ran = new Random();
        Random = Math.abs((ran.nextLong() % 9000L) + 1000L);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT );
        ImageIcon i3 = new ImageIcon(i2);
        JLabel label = new JLabel(i3);
        label.setBounds(100, 10, 100, 100);
        add(label);
        
        
        
        JLabel Formno = new JLabel();
        Formno.setText("APPLICATION FORM NO. " + Random );
        Formno.setBounds(200, 20, 600, 60);
        Formno.setFont(new Font("Raleway", Font.BOLD, 28));
        add(Formno);
        
        
        
        JLabel details = new JLabel();
        details.setText("Page 1: Personal Details"  );
        details.setBounds(300, 60, 300, 60);
        details.setFont(new Font("Raleway", Font.BOLD, 18));
        add(details);
        
        
        
        JLabel name = new JLabel();
        name .setText("Name:"  );
        name .setBounds(100, 140, 200, 60);
        name .setFont(new Font("Raleway", Font.BOLD, 18));
        add(name );
        
        namee = new JTextField();
        namee.setBounds(300, 150, 350, 30);
        namee.setFont(new Font("Raleway", Font.BOLD, 18));
        add(namee);
        
        
        
        JLabel fname = new JLabel();
        fname .setText("Father's Name:"  );
        fname .setBounds(100, 200, 200, 60);
        fname .setFont(new Font("Raleway", Font.BOLD, 18));
        add(fname );
        
        fnamee = new JTextField();
        fnamee.setBounds(300, 210, 350, 30);
        fnamee.setFont(new Font("Raleway", Font.BOLD, 18));
        add(fnamee);
        
    
        
         JLabel DOB = new JLabel();
        DOB.setText("Date of Birth:"  );
        DOB.setBounds(100, 260, 200, 60);
        DOB.setFont(new Font("Raleway", Font.BOLD, 18));
        add(DOB);
        
        dob = new JDateChooser();
        dob.setBounds(300, 270, 350, 30);
        dob.setFont(new Font("Raleway", Font.BOLD, 18));
        add(dob);
        
        
        
         JLabel gender = new JLabel();
        gender.setText("Gender:");
        gender.setBounds(100, 320, 200, 60);
        gender.setFont(new Font("Raleway", Font.BOLD, 18));
        add(gender);
        
        male = new JRadioButton("Male");
        male.setBounds(300, 330, 100, 30);
        male.setFocusable(false);
        male.setBackground(Color.white);
        add(male);
        
        female = new JRadioButton("Female");
        female.setBounds(425, 330, 100, 30);
        female.setFocusable(false);
        female.setBackground(Color.white);
        add(female);
        
        other = new JRadioButton("Other");
        other.setBounds(550, 330, 150, 30);
        other.setFocusable(false);
        other.setBackground(Color.white);
        add(other);
        
        gendergroup = new ButtonGroup();
        gendergroup.add(male);
        gendergroup.add(female);
        gendergroup.add(other);
        
        
        
        JLabel eaddress = new JLabel();
        eaddress.setText("Email Address:");
        eaddress.setBounds(100, 380, 200, 60);
        eaddress.setFont(new Font("Raleway", Font.BOLD, 18));
        add(eaddress);
        
        Eaddress = new JTextField();
        Eaddress.setBounds(300, 390, 350, 30);
        Eaddress.setFont(new Font("Raleway", Font.BOLD, 18));
        add(Eaddress);
        
        
        
        JLabel Mstatus = new JLabel();
        Mstatus.setText("Marital status:" );
        Mstatus.setBounds(100, 440, 200, 60);
        Mstatus.setFont(new Font("Raleway", Font.BOLD, 18));
        add(Mstatus);
        
        married = new JRadioButton("Married");
        married.setBounds(300, 450, 150, 30);
        married.setFocusable(false);
        married.setBackground(Color.white);
        add(married);
        
        unmarried = new JRadioButton("Unmarried");
        unmarried.setBounds(500, 450, 150, 30);
        unmarried.setFocusable(false);
        unmarried.setBackground(Color.white);
        add(unmarried);
        
        Mstatusgroup = new ButtonGroup();
        Mstatusgroup.add(married);
        Mstatusgroup.add(unmarried);
        
        
        
         JLabel Address = new JLabel();
        Address.setText("Address:"  );
        Address.setBounds(100, 500, 200, 60);
        Address.setFont(new Font("Raleway", Font.BOLD, 18));
        add(Address);
        
        address = new JTextField();
        address.setBounds(300, 510, 350, 30);
        address.setFont(new Font("Raleway", Font.BOLD, 18));
        add(address);
        
         JLabel city = new JLabel();
        city.setText("City:");
        city.setBounds(100, 560, 200, 60);
        city.setFont(new Font("Raleway", Font.BOLD, 18));
        add(city);
        
        CITY = new JTextField();
        CITY .setBounds(300, 570, 350, 30);
        CITY .setFont(new Font("Raleway", Font.BOLD, 18));
        add(CITY );
        
        
        
         JLabel Pcode = new JLabel();
        Pcode.setText("Pin Code");
        Pcode.setBounds(100, 620, 200, 60);
        Pcode.setFont(new Font("Raleway", Font.BOLD, 18));
        add(Pcode);
        
        PCODE = new JTextField();
        PCODE.setBounds(300, 630, 350, 30);
        PCODE.setFont(new Font("Raleway", Font.BOLD, 18));
        add(PCODE);
        
        
        
         JLabel state = new JLabel();
        state.setText("State:"  );
        state.setBounds(100, 680, 200, 60);
        state.setFont(new Font("Raleway", Font.BOLD, 18));
        add(state);
        
        STATE = new JTextField();
        STATE.setBounds(300, 690, 350, 30);
        STATE.setFont(new Font("Raleway", Font.BOLD, 18));
        add(STATE);
        
        
        next = new JButton();
        next.setText("Next");
        next.setBounds(550, 750, 100, 30);
        add(next);
        next.setForeground(Color.white);
        next.setBackground(Color.black);
        next.addActionListener(this);
        
        
        setTitle("New Account Application Form - Page 1");
        setLocation(350, 20);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        String formno = "" + Random;
        String name = namee.getText();
        String fname = fnamee.getText();
        String DOB = ((JTextField) dob.getDateEditor().getUiComponent()).getText();
        String gender = null;
        if(male.isSelected()){
            gender = "Male";
        }else if(female.isSelected()){
            gender = "Female";
        }else if(other.isSelected()){
            gender = "Others";
        }
        String email = Eaddress.getText();
        String marital = null;
        if(married.isSelected()){
            marital = "Married";
        }else if(unmarried.isSelected()){
            marital = "Unmarried";
        }
        String addres = address.getText();
        String pin = PCODE.getText();
        String state = STATE.getText();
        String city = CITY.getText();
        
        try{
            if(name.equals("")){
                JOptionPane.showMessageDialog(null, "Name is required");
            }else if(fname.equals("")){
                JOptionPane.showMessageDialog(null, "Papa ka name nahi pta kya....");
            }else if(DOB.equals("")){
                JOptionPane.showMessageDialog(null, "Date of Birth is required");
            }else if(gendergroup.getSelection() == null){
                JOptionPane.showMessageDialog(null, "Aaj tak gender pata nahi chala?? Haha");
            }else if(email.equals("")){
                JOptionPane.showMessageDialog(null, "Email bhar de bhai....");
            }else if(Mstatusgroup.getSelection() == null){
                JOptionPane.showMessageDialog(null, "Shaadi Shuda ho ya nahi??");
            }else if(addres.equals("")){
                JOptionPane.showMessageDialog(null, "Rehne ka thikana nahi hai... Aur paise rakhne aye hai... lol");
            }else if(pin.equals("")){
                JOptionPane.showMessageDialog(null, "Pin code of ........., Apne district ka name dal, google pe search kar aur bhar");
            }else if(state.equals("")){
                JOptionPane.showMessageDialog(null, "Bhai state nahi pta...? rehne de...:(");
            }else if(city.equals("")){
                JOptionPane.showMessageDialog(null, "lol");
            }else{
                Conn c = new Conn();
                String query = "insert into signup values('"+formno+"', '"+name+"', '"+fname+"', '"+DOB+"', '"+gender+"', '"+email+"', '"+marital+"', '"+addres+"', '"+pin+"', '"+city+"', '"+state+"')";
                c.s.executeUpdate(query);
                System.out.println(query);
                
                setVisible(false);
                new SignupTwo(formno).setVisible(true);
            }
        }catch(Exception e){
            System.out.println(e);
        }
        
    }
    
    public static void main(String[] args){
        new SignupOne();
    }

    
    
}
