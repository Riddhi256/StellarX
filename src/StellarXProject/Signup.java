package StellarXProject;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class Signup extends JFrame implements ActionListener {

    JButton create, back;
    JTextField nametf, usertf, passtf, authtf;
    Choice dept;

    Signup() {
        setSize(900, 600);
        setLocation(350, 150);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // Panel p1
        JPanel p1 = new JPanel();
        p1.setBackground(new Color(230, 230, 250));
        p1.setBounds(0, 0, 500, 600);
        p1.setLayout(null);
        add(p1);

        // Name
        JLabel namelbl = new JLabel("Name");
        namelbl.setBounds(30, 20, 200, 25);
        namelbl.setFont(new Font("CENTURY GOTHIC", Font.PLAIN, 20));
        p1.add(namelbl);

        nametf = new JTextField();
        nametf.setBounds(200, 20, 270, 25);
        nametf.setFont(new Font("CENTURY GOTHIC", Font.PLAIN, 20));
        nametf.setBorder(BorderFactory.createEmptyBorder());
        p1.add(nametf);

        // Username
        JLabel userLbl = new JLabel("Username");
        userLbl.setBounds(30, 70, 200, 25);
        userLbl.setFont(new Font("CENTURY GOTHIC", Font.PLAIN, 20));
        p1.add(userLbl);

        usertf = new JTextField();
        usertf.setBounds(200, 70, 270, 25);
        usertf.setFont(new Font("CENTURY GOTHIC", Font.PLAIN, 20));
        usertf.setBorder(BorderFactory.createEmptyBorder());
        p1.add(usertf);

        // Password
        JLabel passlbl = new JLabel("Password");
        passlbl.setBounds(30, 120, 200, 25);
        passlbl.setFont(new Font("CENTURY GOTHIC", Font.PLAIN, 20));
        p1.add(passlbl);

        passtf = new JTextField();
        passtf.setBounds(200, 120, 270, 25);
        passtf.setFont(new Font("CENTURY GOTHIC", Font.PLAIN, 20));
        passtf.setBorder(BorderFactory.createEmptyBorder());
        p1.add(passtf);

        // Validation Key
        JLabel authlbl = new JLabel("Validation Key");
        authlbl.setBounds(30, 170, 200, 25);
        authlbl.setFont(new Font("CENTURY GOTHIC", Font.PLAIN, 20));
        p1.add(authlbl);

        authtf = new JTextField();
        authtf.setBounds(200, 170, 270, 25);
        authtf.setFont(new Font("CENTURY GOTHIC", Font.PLAIN, 20));
        authtf.setBorder(BorderFactory.createEmptyBorder());
        p1.add(authtf);

        // Note label
        JLabel note = new JLabel("<html>***Departmental Choice is for revalidating the validation code entered "
                + "and the selected department make sure you enter it properly as no further changes "
                + "can be made to this***</html>");
        note.setBounds(30, 220, 445, 60);
        note.setFont(new Font("CENTURY GOTHIC", Font.BOLD, 14));
        note.setOpaque(true);
        note.setBackground(new Color(210, 190, 250));
        note.setForeground(Color.DARK_GRAY);
        p1.add(note);

        // Department Choice
        dept = new Choice();
        dept.add("Planetary Science Division");
        dept.add("Astrophysics Division");
        dept.add("Earth Observation & Remote Sensing");
        dept.add("Spacecraft Engineering");
        dept.add("Propulsion Systems Division");
        dept.add("Avionics & Control Systems");
        dept.add("Mission Operations");
        dept.add("Robotics & Automation");
        dept.add("Materials Science & Thermal Protection");
        dept.add("Human Spaceflight Engineering");

        JLabel Department = new JLabel("Department");
        Department.setBounds(30, 300, 170, 25);
        Department.setFont(new Font("CENTURY GOTHIC", Font.PLAIN, 20));
        p1.add(Department);

        dept.setBounds(200, 300, 270, 25);
        dept.setFont(new Font("CENTURY GOTHIC", Font.PLAIN, 16));
        p1.add(dept);

        // Result label
        JLabel result = new JLabel("");
        result.setBounds(30, 360, 400, 25);
        result.setFont(new Font("CENTURY GOTHIC",Font.BOLD,16));
        p1.add(result);

        // Dept code mapping
        HashMap<String, String> deptCodes = new HashMap<>();
        deptCodes.put("Planetary Science Division", "101");
        deptCodes.put("Astrophysics Division", "102");
        deptCodes.put("Earth Observation & Remote Sensing", "103");
        deptCodes.put("Spacecraft Engineering", "104");
        deptCodes.put("Propulsion Systems Division", "105");
        deptCodes.put("Avionics & Control Systems", "106");
        deptCodes.put("Mission Operations", "107");
        deptCodes.put("Robotics & Automation", "108");
        deptCodes.put("Materials Science & Thermal Protection", "109");
        deptCodes.put("Human Spaceflight Engineering", "110");

        // Check button
        JButton checkBtn = new JButton("Check Data");

        checkBtn.setBounds(200, 330, 150, 30);
        checkBtn.setBackground(new Color(230,230,250));
        checkBtn.setFont(new Font("CENTURY GOTHIC" , Font.BOLD, 16));
        checkBtn.setForeground(Color.DARK_GRAY);
        checkBtn.setBorder(new LineBorder(new Color(108,48,130)));

        //checkBtn.setBorder(new LineBorder(new Color(108,48,130)));

        p1.add(checkBtn);

        checkBtn.addActionListener(e -> {
            String enteredCode = authtf.getText().trim();
            String selectedDept = dept.getSelectedItem();

            if (deptCodes.get(selectedDept).equals(enteredCode)) {
                result.setText("✅ Validation Successful!");
                result.setForeground(new Color(58, 143, 7));
            } else {
                result.setText("❌ Validation Failed!");
                result.setForeground(Color.RED);
            }
        });

        JLabel note1 = new JLabel("<html>***If the validation is successful then only submit the data to create the account otherwise reverify the department code***</html>");
        note1.setBounds(30, 390, 445, 50);
        note1.setFont(new Font("CENTURY GOTHIC", Font.BOLD, 14));
        note1.setOpaque(true);
        note1.setBackground(new Color(210, 190, 250));
        note1.setForeground(Color.DARK_GRAY);
        p1.add(note1);

        create = new JButton("Create");
        create.setBounds(30, 460, 100, 30);
        create.setBackground(new Color(230,230,250));
        create.setFont(new Font("CENTURY GOTHIC" , Font.BOLD, 16));
        create.setForeground(Color.DARK_GRAY);
        create.setBorder(new LineBorder(new Color(108,48,130)));
        create.addActionListener(this);
        p1.add(create);

        back = new JButton("Back");
        back.setBounds(250, 460, 100, 30);
        back.setBackground(new Color(230,230,250));
        back.setFont(new Font("CENTURY GOTHIC" , Font.BOLD, 16));
        back.setForeground(Color.DARK_GRAY);
        back.setBorder(new LineBorder(new Color(108,48,130)));
        back.addActionListener(this);
        p1.add(back);

        //Add image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/signup1.jpg"));
        Image i2 = i1.getImage().getScaledInstance(400,600, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(500, 0, 400, 600);
        add(image);



        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
         if (ae.getSource() == back) {
            setVisible(false);
            new Login();//Creating an object of login class so thet when we press back button we can go to login page
        }
         else if(ae.getSource()==create)
         {
             //name username password validationkey department
             String username = usertf.getText();
             String name=nametf.getText();
             String password=passtf.getText();
             int authkey=Integer.parseInt(authtf.getText());
             String department=dept.getSelectedItem();

             //Validation to check if the fields are filled
             if(username.isEmpty() || name.isEmpty() || password.isEmpty())
             {
                 JOptionPane.showMessageDialog(null,"All fields are necessary to be filled out");
                 return;
             }

             //Query to be executed
             //name username password authkey department
             String query = "INSERT INTO Employees (name, username, password, authkey, department) " +
                     "VALUES ('" + name + "', '" + username + "', '" + password + "', " + authkey + ", '" + department + "')";

             try
             {
                 //creating connection with the database
                 Conn c = new Conn();
                 c.stmt.executeUpdate(query);

                 JOptionPane.showMessageDialog(null,"Account created successfully");

                 setVisible(false);
                 new Login();

             } catch (Exception e) {
                 e.printStackTrace();
             }
         }
    }

    public static void main(String[] args) {
        new Signup();
    }
}
