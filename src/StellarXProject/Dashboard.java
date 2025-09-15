package StellarXProject;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dashboard extends JFrame implements ActionListener {

    JButton view,planets,fuel,satellite,mission,info;
    String username;
    Dashboard(String username)
    {
        this.username=username;

        //creating the frame
        setTitle("StellarX");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(null);

        //creating a panel
        JPanel p1=new JPanel();
        p1.setLayout(null);
        p1.setBackground(new Color(236,230,255));
        p1.setBounds(0, 0 , 1600, 80);
        add(p1);

//        //Adding image at dashboard
//        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/Logo.png"));
//        Image i2 = i1.getImage().getScaledInstance(150,150, Image.SCALE_DEFAULT);
//        ImageIcon i3 = new ImageIcon(i2);
//        JLabel icon = new JLabel(i3);
//        icon.setBounds(5,5,200,90);
//        p1.add(icon);

        JLabel Logo=new JLabel("StellarX");
        Logo.setBounds(20,5,200,70);
        Logo.setFont(new Font("CENTURY GOTHIC",Font.BOLD,35));
        Logo.setOpaque(true);
        Logo.setForeground(Color.DARK_GRAY);
        Logo.setBackground(new Color(236,230,255));
        p1.add(Logo);


        //creating a 2nd panel
        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBackground(new Color(224,214,250));
        p2.setBounds(0,80,300,900);
        add(p2);

        //Setting image in the remaining dashboard
        ImageIcon i4 = new ImageIcon(ClassLoader.getSystemResource("icons/Dashboard3.jpg"));
        Image i5 = i4.getImage().getScaledInstance(1300, 750, Image.SCALE_DEFAULT);
        ImageIcon i6 = new ImageIcon(i5);
        JLabel image = new JLabel(i6);
        image.setBounds(300 , 80, 1300, 750);
        add(image);

        //adding button to view the profile
        view = new JButton("View Profile");
        view.setBounds(0, 0, 300, 50);
        view.setBackground(new Color(227,218,255));
        view.setForeground(new Color(85, 20, 90));
        view.setFont(new Font("CENTURY GOTHIC" , Font.BOLD, 20));
        view.addActionListener(this);
        view.setHorizontalAlignment(SwingConstants.LEFT);
        view.setBorder(new LineBorder(new Color(0,0,0), 2));
        //view.setBorder(new EmptyBorder(10, 20, 10, 20));
        //view.setBorder(new RoundedBorder(20)); // Rounded corner border
        view.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                view.setBackground(new Color(200, 180, 240));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                view.setBackground(new Color(227,218,255));
            }
        });
        p2.add(view);

        //adding button for planetary alignments
        planets = new JButton("Planetary Alignments");
        planets.setBounds(0, 50, 300, 50);
        planets.setBackground(new Color(227,218,255));
        planets.setForeground(new Color(85, 20, 90));
        planets.setFont(new Font("CENTURY GOTHIC" , Font.BOLD, 20));
        planets.addActionListener(this);
        planets.setHorizontalAlignment(SwingConstants.LEFT);
        p2.add(planets);
        //planets.setBorder(new RoundedBorder(20));
        planets.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                planets.setBackground(new Color(200, 180, 240));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                planets.setBackground(new Color(227,218,255));
            }
        });
        planets.setBorder(new LineBorder(new Color(0,0,0), 2));
        planets.addActionListener(this);

        //button for satellite positions
        satellite = new JButton("RealTime Satellite Positions");
        satellite.setBounds(0, 100, 300, 50);
        satellite.setBackground(new Color(227,218,255));
        satellite.setForeground(new Color(85, 20, 90));
        satellite.setFont(new Font("CENTURY GOTHIC" , Font.BOLD, 20));
        satellite.addActionListener(this);
        satellite.setHorizontalAlignment(SwingConstants.LEFT);
        //satellite.setBorder(new RoundedBorder(20));
        satellite.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                satellite.setBackground(new Color(200, 180, 240));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                satellite.setBackground(new Color(227,218,255));
            }
        });
        satellite.setBorder(new LineBorder(new Color(0,0,0), 2));
        p2.add(satellite);

        //button for calculating the fuel required and efficiency
        fuel = new JButton("Fuel Efficiency");
        fuel.setBounds(0, 150, 300, 50);
        fuel.setBackground(new Color(227,218,255));
        fuel.setForeground(new Color(85, 20, 90));
        fuel.setFont(new Font("CENTURY GOTHIC" , Font.BOLD, 20));
        fuel.addActionListener(this);
        fuel.setHorizontalAlignment(SwingConstants.LEFT);
        //fuel.setBorder(new RoundedBorder(20));
        fuel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                fuel.setBackground(new Color(200, 180, 240));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                fuel.setBackground(new Color(227,218,255));
            }
        });
        fuel.setBorder(new LineBorder(new Color(0,0,0), 2));
        p2.add(fuel);

        //mission logs
        mission = new JButton("Mission Logs");
        mission.setBounds(0, 200, 300, 50);
        mission.setBackground(new Color(227,218,255));
        mission.setForeground(new Color(85, 20, 90));
        mission.setFont(new Font("CENTURY GOTHIC" , Font.BOLD, 20));
        mission.addActionListener(this);
        mission.setHorizontalAlignment(SwingConstants.LEFT);
        //mission.setBorder(new RoundedBorder(20));
        mission.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                mission.setBackground(new Color(200, 180, 240));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                mission.setBackground(new Color(227,218,255));
            }
        });
        mission.setBorder(new LineBorder(new Color(0,0,0), 2));
        p2.add(mission);

        //button to view all the people working in a specific department and the work that a department does
        info = new JButton("Department Information");
        info.setBounds(0, 250, 300, 50);
        info.setBackground(new Color(227,218,255));
        info.setForeground(new Color(85, 20, 90));
        info.setFont(new Font("CENTURY GOTHIC" , Font.BOLD, 20));
        info.addActionListener(this);
        info.setHorizontalAlignment(SwingConstants.LEFT);
        //info.setBorder(new RoundedBorder(20));
        info.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                info.setBackground(new Color(200, 180, 240));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                info.setBackground(new Color(227,218,255));
            }
        });
        info.setBorder(new LineBorder(new Color(0,0,0), 2));
        p2.add(info);


        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==satellite){
            new SatelliteVisualizer().setVisible(true);
        }
        else if(ae.getSource() == planets){
            new NewPlanetaryPositionVisualizer().setVisible(true);
        }
        else if(ae.getSource() == fuel){
            new FuelEfficiency().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Dashboard(" ");
    }
}
