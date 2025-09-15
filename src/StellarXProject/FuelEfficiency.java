package StellarXProject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.LinkedHashMap;
import java.util.Map;

public class FuelEfficiency extends JFrame implements ActionListener {

    JButton calFuel, back;
    JLabel distanceLabel, solarLabel, fuelLabel;
    Choice from ,to;
    //private JComboBox<String> fromCombo, toCombo;
    private final Map<String, FuelEfficiencyCalculator.SpaceObject> objects = new LinkedHashMap<>();

    static class SpaceObject {
        String name;
        double distanceFromSunKm; // for planets: orbital radius, for satellites: Earth's orbital radius + altitude

        SpaceObject(String name, double distanceFromSunKm) {
            this.name = name;
            this.distanceFromSunKm = distanceFromSunKm;
        }
    }

    public FuelEfficiency(){
        setTitle("Fuel Efficiency Calculator - StellarX");
        //setSize(600, 400);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        //setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        //setLayout(new BorderLayout());
        setLayout(null);
        getContentPane().setBackground(new Color(225, 215, 234));

        initObjects();

        //label for the Fuel Efficiency Calculator
        JLabel text = new JLabel("FUEL EFFICIENCY CALCULATOR");
        text.setBounds(100, 10, 350, 30);
        text.setForeground(new Color(170, 51 ,106));
        text.setFont(new Font("CENTURY GOTHIC", Font.BOLD, 22));
        add(text);



        //Creating label for the from
        JLabel lblfrom = new JLabel("Source : ");
        lblfrom.setBounds(10, 60, 200, 20);
        lblfrom.setForeground(new Color(170, 51 ,106));
        lblfrom.setFont(new Font("CENTURY GOTHIC", Font.PLAIN, 18));
        add(lblfrom);

        //Dropdown for the type of hotel room
        //Drodown for the hotel
        from = new Choice();
        from.add("Mercury");
        from.add("Venus");
        from.add("Earth");
        from.add("Mars");
        from.add("Jupiter");
        from.add("Saturn");
        from.add("Uranus");
        from.add("Neptune");
        from.add("Moon");
        from.add("ISS");
        from.add("Hubble");
        from.add("GPS IIR-1");
        from.add("INSAT-3DR");
        from.add("Galileo-FOC FM15");
        from.setBounds(230, 60, 200, 30);
        add(from);


        //Creating label for the to
        JLabel lblto = new JLabel("Destination : ");
        lblto.setBounds(10, 100, 200, 20);
        lblto.setForeground(new Color(170, 51 ,106));
        lblto.setFont(new Font("CENTURY GOTHIC", Font.PLAIN, 18));
        add(lblto);

        //Dropdown for the type of hotel room
        //Drodown for the hotel
        to = new Choice();
        to.add("Mercury");
        to.add("Venus");
        to.add("Earth");
        to.add("Mars");
        to.add("Jupiter");
        to.add("Saturn");
        to.add("Uranus");
        to.add("Neptune");
        to.add("Moon");
        to.add("ISS");
        to.add("Hubble");
        to.add("GPS IIR-1");
        to.add("INSAT-3DR");
        to.add("Galileo-FOC FM15");
        to.setBounds(230, 100, 200, 30);
        add(to);


        //Label for the distance
        JLabel lbldistance = new JLabel("Distance : ");
        lbldistance.setBounds(10, 150, 100, 30);
        lbldistance.setForeground(new Color(170, 51 ,106));
        lbldistance.setFont(new Font("CENTURY GOTHIC", Font.BOLD, 18));
        add(lbldistance);

        distanceLabel = new JLabel();
        distanceLabel.setBounds(110, 150, 200, 30);
        distanceLabel.setForeground(new Color(170, 51 ,106));
        distanceLabel.setFont(new Font("CENTURY GOTHIC", Font.PLAIN, 18));
        add(distanceLabel);



        //Label for the solar efficiency
        JLabel lblsolar = new JLabel("Solar Energy Contribution : ");
        lblsolar.setBounds(10, 180, 250, 30);
        lblsolar.setForeground(new Color(170, 51 ,106));
        lblsolar.setFont(new Font("CENTURY GOTHIC", Font.BOLD, 18));
        add(lblsolar);

        solarLabel = new JLabel();
        solarLabel.setBounds(270, 180, 200, 30);
        solarLabel.setForeground(new Color(170, 51 ,106));
        solarLabel.setFont(new Font("CENTURY GOTHIC", Font.PLAIN, 18));
        add(solarLabel);



        //Label for the solar efficiency
        JLabel lblfuel = new JLabel("Fuel required : ");
        lblfuel.setBounds(10, 210, 150, 30);
        lblfuel.setForeground(new Color(170, 51 ,106));
        lblfuel.setFont(new Font("CENTURY GOTHIC", Font.BOLD, 18));
        add(lblfuel);

        fuelLabel = new JLabel();
        fuelLabel.setBounds(180, 210, 200, 30);
        fuelLabel.setForeground(new Color(170, 51 ,106));
        fuelLabel.setFont(new Font("CENTURY GOTHIC", Font.PLAIN, 18));
        add(fuelLabel);


        // Adding button to go back (put inside controlPanel)
        back = new JButton("Back");
        back.setBounds(300, 300, 100, 30);
        back.setForeground(new Color(224, 189, 248, 205));
        back.setFont(new Font("CENTURY GOTHIC" , Font.BOLD, 20));
        back.setBackground(Color.DARK_GRAY);
        back.addActionListener(this);
        add(back);


        //Adding button to calculate the fuel efficiency
        calFuel = new JButton("Calculate Fuel");
        calFuel.setBounds(50, 300, 200, 30);
        calFuel.setForeground(new Color(224, 189, 248, 205));
        calFuel.setFont(new Font("CENTURY GOTHIC" , Font.BOLD, 20));
        calFuel.setBackground(Color.DARK_GRAY);
        calFuel.addActionListener(this);
        add(calFuel);


        //Adding image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/fuel.jpg"));
        Image i2 = i1.getImage().getScaledInstance(500,400, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(500, 50, 500, 400);
        add(image);

        setVisible(true);

    }


    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==back){
            setVisible(false);
        }
        else if(ae.getSource() == calFuel){
            calculateFuel();
        }
    }

    private void initObjects() {
        // NASA Planet distances from Sun (km)
        objects.put("Mercury", new FuelEfficiencyCalculator.SpaceObject("Mercury", 57909227));
        objects.put("Venus", new FuelEfficiencyCalculator.SpaceObject("Venus", 108209475));
        objects.put("Earth", new FuelEfficiencyCalculator.SpaceObject("Earth", 149598262));
        objects.put("Mars", new FuelEfficiencyCalculator.SpaceObject("Mars", 227943824));
        objects.put("Jupiter", new FuelEfficiencyCalculator.SpaceObject("Jupiter", 778340821));
        objects.put("Saturn", new FuelEfficiencyCalculator.SpaceObject("Saturn", 1426666422));
        objects.put("Uranus", new FuelEfficiencyCalculator.SpaceObject("Uranus", 2870658186L));
        objects.put("Neptune", new FuelEfficiencyCalculator.SpaceObject("Neptune", 4498396441L));

        // Satellite altitudes from Earth's surface (km)
        double earthRadiusFromSun = 149598262; // Earth's orbital radius in km
        objects.put("ISS", new FuelEfficiencyCalculator.SpaceObject("ISS", earthRadiusFromSun + 408));
        objects.put("Hubble", new FuelEfficiencyCalculator.SpaceObject("Hubble", earthRadiusFromSun + 540));
        objects.put("GPS IIR-1", new FuelEfficiencyCalculator.SpaceObject("GPS IIR-1", earthRadiusFromSun + 20200));
        objects.put("INSAT-3DR", new FuelEfficiencyCalculator.SpaceObject("INSAT-3DR", earthRadiusFromSun + 35786));
        objects.put("Galileo-FOC FM15", new FuelEfficiencyCalculator.SpaceObject("Galileo-FOC FM15", earthRadiusFromSun + 23222));
    }

    private void calculateFuel() {
        String src = from.getSelectedItem();
        String dest = to.getSelectedItem();

        if (src.equals(dest)) {
            JOptionPane.showMessageDialog(this, "Select two different objects!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double dist = Math.abs(objects.get(src).distanceFromSunKm - objects.get(dest).distanceFromSunKm);

        // Solar energy contribution
        double solarPercent;
        if (Math.max(objects.get(src).distanceFromSunKm, objects.get(dest).distanceFromSunKm) <= 227943824) {
            solarPercent = 30; // within Mars orbit
        } else {
            solarPercent = 10; // outer planets
        }

        double fuelRequired = dist * 0.05 * (1 - solarPercent / 100.0);

        distanceLabel.setText(String.format("%.2f million km", dist / 1_000_000));
        solarLabel.setText(String.format("%.0f%%", solarPercent));
        fuelLabel.setText(String.format("%.2f kg", fuelRequired));
    }

    public static void main(String[] main){
        new FuelEfficiency();
    }
}




