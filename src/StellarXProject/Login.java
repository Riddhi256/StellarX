package StellarXProject;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JTextField usernametf, passwordtf, authkeytf;
    JButton login,signup;

    Login()
    {
       setSize(900,400);
       setLocation(350,200);
       setLayout(null);

       getContentPane().setBackground(Color.WHITE);

       JPanel p1= new JPanel();
       p1.setBackground(new Color(230,230,250));
       p1.setBounds(0,0,400,400);
       p1.setLayout(null);
       add(p1);

       ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/LoginImage.jpg"));
       Image i2=i1.getImage().getScaledInstance(400,380,Image.SCALE_DEFAULT);
       ImageIcon i3= new ImageIcon(i2);
       JLabel image=new JLabel(i3);
       image.setBounds(0,0,400,380);
       p1.add(image);

       //panel part 2 for the textboxes
        JPanel p2= new JPanel();
        p2.setLayout(null);
        p2.setBounds(400,30,450,300);
        add(p2);

        //label for the username
        JLabel userlabel= new JLabel("Username");
        userlabel.setBounds(60,10,100,25);
        userlabel.setFont(new Font("CENTURY GOTHIC",Font.PLAIN,20));
        p2.add(userlabel);

        //username textbox
        usernametf= new JTextField();
        usernametf.setBounds(60,40,300,30);
        usernametf.setBorder(BorderFactory.createEmptyBorder());
        usernametf.setFont(new Font("CENTURY GOTHIC", Font.PLAIN,18));
        p2.add(usernametf);

        //password label
        JLabel passlabel=new JLabel("Password");
        passlabel.setBounds(60,90,100,25);
        passlabel.setFont(new Font("CENTURY GOTHIC",Font.PLAIN,20));
        p2.add(passlabel);

        //textbox for password
        passwordtf=new JTextField();
        passwordtf.setBounds(60,120,300,30);
        passwordtf.setBorder(BorderFactory.createEmptyBorder());
        passwordtf.setFont(new Font("CENTURY GOTHIC",Font.PLAIN,18));
        p2.add(passwordtf);

        //Authentication Key
        JLabel authlabel=new JLabel("Authentication Key");
        authlabel.setBounds(60,170,200,25);
        authlabel.setFont(new Font("CENTURY GOTHIC",Font.PLAIN,20));
        p2.add(authlabel);

        //textbox for authkry
        authkeytf=new JTextField();
        authkeytf.setBounds(60,200,300,30);
        authkeytf.setBorder(BorderFactory.createEmptyBorder());
        authkeytf.setFont(new Font("CENTURY GOTHIC",Font.PLAIN,18));
        p2.add(authkeytf);

        //button for login
        login= new JButton("Login");
        login.setBounds(60,240,130,30);
        login.setBackground(new Color(230,230,250));
        login.setForeground(Color.DARK_GRAY);
        login.setFont(new Font("CENTURY GOTHIC",Font.PLAIN,20));
        login.setBorder(new LineBorder(new Color(108,48,130)));
        login.addActionListener(this);
        p2.add(login);

        //button for signup
        signup = new JButton("Sign Up");
        signup.setBounds(230, 240, 130, 30);
        signup.setBackground(new Color(230,230,250 ));
        signup.setFont(new Font("CENTURY GOTHIC" , Font.PLAIN, 20));
        signup.setForeground(Color.DARK_GRAY);
        signup.setBorder(new LineBorder(new Color(108,48,130)));
        signup.addActionListener(this);
        p2.add(signup);

        //button for signup


       setVisible(true);
    }

    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==login)
        {
            try
            {
                String username=usernametf.getText();
                String password=passwordtf.getText();
                String authkey=authkeytf.getText();

                String query = "SELECT * FROM Employees where username = '"+username+"' AND password = '"+password+"' AND authkey = '"+authkey+"'";

                Conn c= new Conn();
                ResultSet rs =  c.stmt.executeQuery(query);
                if(rs.next()){
                    setVisible(false);
                    new Loading(username);
                }
                else{
                    JOptionPane.showMessageDialog(null, "Incorrect username or password");
                }


            } catch (Exception e) {
                e.printStackTrace();
            }

        }
        else if(ae.getSource()==signup)
        {
            setVisible(false);
            new Signup();
        }
    }

    public static void main(String[] args) {
        Login l = new Login();
    }
}
