package bank.management.system;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;


public class SignupTwo extends JFrame implements ActionListener{
    
    JTextField panTextField, adharTextField;
    JRadioButton SCyes, SCno, EAyes, EAno;
    ButtonGroup SCgroup, EAgroup;
    JButton next;
    JComboBox Religion, Category, IncomeCategory, OccuPation, EQUALIFICATION;
    String formno;
    
    SignupTwo(String formno){
        this.formno = formno;
        setSize(800, 850);
        setLocation(350, 10);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        JLabel details = new JLabel();
        details.setText("Page 2: Additional Details");
        details.setBounds(200, 30, 600, 60);
        details.setFont(new Font("Raleway", Font.BOLD, 38));
        add(details);
        
        
        
        JLabel religion = new JLabel();
        religion.setText("Religion:");
        religion.setBounds(80, 120, 200, 40);
        religion.setFont(new Font("Raleway", Font.BOLD, 18));
        add(religion);
        
        String valReligion[] = {"Hindu", "Muslim", "Sikh", "Christian", "Other"};
        Religion = new JComboBox(valReligion);
        Religion.setBounds(330, 130, 350, 30);
        Religion.setBackground(Color.white);
        Religion.setFont(new Font("Raleway", Font.BOLD, 18));
        add(Religion);
        
        
        
        
        JLabel category = new JLabel();
        category.setText("Category:");
        category.setBounds(80, 190, 200, 40);
        category.setFont(new Font("Raleway", Font.BOLD, 18));
        add(category);
        
        String valCategory[] = {"General", "OBC", "ST", "SC", "Other"};
        Category = new JComboBox(valCategory);
        Category.setBounds(330, 190, 350, 30);
        Category.setBackground(Color.white);
        Category.setFont(new Font("Raleway", Font.BOLD, 18));
        add(Category);
        
        
        
        JLabel Income = new JLabel();
        Income.setText("Income:");
        Income.setBounds(80, 260, 200, 40);
        Income.setFont(new Font("Raleway", Font.BOLD, 18));
        add(Income);
        
        String valIncomecategory[] = {"0-1,00,000", "1,00,000-5,00,000", "5,00,000-10,00,000",  "10,00,000-20,00,000", ">20,00,000"};
        IncomeCategory = new JComboBox(valIncomecategory);
        IncomeCategory.setBounds(330, 260, 350, 30);
        IncomeCategory.setBackground(Color.white);
        IncomeCategory.setFont(new Font("Raleway", Font.BOLD, 18));
        add(IncomeCategory);
        
        
        
        JLabel EQualification = new JLabel();
        EQualification.setText("Educaional ");
        EQualification.setBounds(80, 330, 200, 40);
        EQualification.setFont(new Font("Raleway", Font.BOLD,18));
        add(EQualification);
        
        JLabel Qualification = new JLabel();
        Qualification.setText("Qualification:");
        Qualification.setBounds(80, 350, 200, 40);
        Qualification.setFont(new Font("Raleway", Font.BOLD,18));
        add(Qualification);
        
        String equalification[] = {"Matric", "Intermediate", "Graduate",  "Post-Graduate", "Doctrate"};
        EQUALIFICATION = new JComboBox(equalification);
        EQUALIFICATION.setBounds(330, 340, 350, 30);
        EQUALIFICATION.setBackground(Color.white);
        EQUALIFICATION.setFont(new Font("Raleway", Font.BOLD, 18));
        add(EQUALIFICATION);
        
        
        
        
        JLabel Occupation = new JLabel();
        Occupation.setText("Occupation");
        Occupation.setBounds(80, 410, 200, 40);
        Occupation.setFont(new Font("Raleway", Font.BOLD, 18));
        add(Occupation);
        
        String occupation[] = {"Salaried", "Self-Employed", "Buisness", "Student",  "Retired", "Other"};
        OccuPation = new JComboBox(occupation);
        OccuPation.setBounds(330, 410, 350, 30);
        OccuPation.setBackground(Color.white);
        OccuPation.setFont(new Font("Raleway", Font.BOLD, 18));
        add(OccuPation);
        
        
        
        JLabel pan = new JLabel();
        pan.setText("PAN Number:");
        pan.setBounds(80, 470, 200, 40);
        pan.setFont(new Font("Raleway", Font.BOLD, 18));
        add(pan);
        
        panTextField = new JTextField();
        panTextField.setBounds(330, 480, 350, 30);
        panTextField.setFont(new Font("Raleway", Font.BOLD, 18));
        add(panTextField);
        
        JLabel adhar = new JLabel();
        adhar.setText("Adhar Number:");
        adhar.setBounds(80, 540, 200, 40);
        adhar.setFont(new Font("Raleway", Font.BOLD, 18));
        add(adhar);
        
        adharTextField = new JTextField();
        adharTextField.setBounds(330, 550, 350, 30);
        adharTextField.setFont(new Font("Raleway", Font.BOLD, 18));
        add(adharTextField);
        
        
        
        JLabel seniorCitizen = new JLabel();
        seniorCitizen.setText("Senior Citizen:");
        seniorCitizen.setBounds(80, 610, 200, 40);
        seniorCitizen.setFont(new Font("Raleway", Font.BOLD, 18));
        add(seniorCitizen);
        
        SCyes = new JRadioButton("Yes");
        SCyes.setBounds(330, 620, 150, 40);
        SCyes.setFont(new Font("Raleway", Font.BOLD, 18));
        SCyes.setBackground(Color.white);
        SCyes.setFocusable(false);
        add(SCyes);
        
        SCno = new JRadioButton("No");
        SCno.setBounds(500, 620, 150, 40);
        SCno.setFont(new Font("Raleway", Font.BOLD, 18));
        SCno.setBackground(Color.white);
        SCno.setFocusable(false);
        add(SCno);
        
        SCgroup = new ButtonGroup();
        SCgroup.add(SCno);
        SCgroup.add(SCyes);
        
        
        
        JLabel ExistingAcc = new JLabel();
        ExistingAcc.setText("Existing Account:");
        ExistingAcc.setBounds(80, 680, 200, 40);
        ExistingAcc.setFont(new Font("Raleway", Font.BOLD, 18));
        add(ExistingAcc);
        
        EAyes = new JRadioButton("Yes");
        EAyes.setBounds(330, 690, 150, 40);
        EAyes.setFont(new Font("Raleway", Font.BOLD, 18));
        EAyes.setBackground(Color.white);
        EAyes.setFocusable(false);
        add(EAyes);
        
        EAno = new JRadioButton("No");
        EAno.setBounds(500, 690, 150, 40);
        EAno.setFont(new Font("Raleway", Font.BOLD, 18));
        EAno.setBackground(Color.white);
        EAno.setFocusable(false);
        add(EAno);
        
        EAgroup = new ButtonGroup();
        EAgroup.add(EAyes);
        EAgroup.add(EAno);
        
        
        
        next = new JButton("Next");
        next.setBounds(650,740, 100, 40);
        next.setFont(new Font("Raleway", Font.BOLD, 18));
        next.setBackground(Color.black);
        next.setForeground(Color.white);
        next.setFocusable(false);
        next.addActionListener(this);
        add(next);
        
        
        
        setTitle("NEW ACCOUNT APPLICATION FORM-PAGE 2");
        setVisible(true);
        
    }
    
    public void actionPerformed(ActionEvent e) {
        String sreligion = (String) Religion.getSelectedItem();
        String scategory = (String) Category.getSelectedItem();
        String sincome = (String) IncomeCategory.getSelectedItem();
        String sequalificaton = (String) EQUALIFICATION.getSelectedItem();
        String soccupation = (String) OccuPation.getSelectedItem();
        String pan = panTextField.getText();
        String adhar = adharTextField.getText();
        String seniorcitizen = null;
        if(SCyes.isSelected()){
            seniorcitizen = "Yes";
        }
        else if(SCno.isSelected()){
            seniorcitizen = "No";
        }
        String existingacc = null;
        if(EAyes.isSelected()){
            existingacc = "Yes";
        }else if(EAno.isSelected()){
            existingacc = "No";
        }
        try{
            Conn c = new Conn();
            String  query = "insert into SignupTwo value('"+formno+"', '"+sreligion+"', '"+scategory+"', '"+sincome+"', '"+sequalificaton+"', '"+soccupation+"', '"+pan+"', '"+adhar+"', '"+seniorcitizen+"', '"+existingacc+"')";
            c.s.executeUpdate(query);
            System.out.println(query);
            
            setVisible(false);
            new SignupThree(formno).setVisible(true);
        } catch (Exception ae){
            System.out.println(ae);
        }
    }
    
    public static void main(String [] args){
        new SignupTwo("");
    }
}
