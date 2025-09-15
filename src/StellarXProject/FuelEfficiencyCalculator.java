package StellarXProject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.LinkedHashMap;
import java.util.Map;

public class FuelEfficiencyCalculator extends JFrame {

    static class SpaceObject {
        String name;
        double distanceFromSunKm; // for planets: orbital radius, for satellites: Earth's orbital radius + altitude

        SpaceObject(String name, double distanceFromSunKm) {
            this.name = name;
            this.distanceFromSunKm = distanceFromSunKm;
        }
    }

    private final Map<String, SpaceObject> objects = new LinkedHashMap<>();
    private JComboBox<String> fromCombo, toCombo;
    private JLabel distanceLabel, solarLabel, fuelLabel;

    public FuelEfficiencyCalculator() {
        setTitle("Fuel Efficiency Calculator - StellarX");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        initObjects();

        JPanel topPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        topPanel.add(new JLabel("From:"));
        fromCombo = new JComboBox<>(objects.keySet().toArray(new String[0]));
        topPanel.add(fromCombo);

        topPanel.add(new JLabel("To:"));
        toCombo = new JComboBox<>(objects.keySet().toArray(new String[0]));
        topPanel.add(toCombo);

        JButton calcButton = new JButton("Calculate Fuel");
        topPanel.add(calcButton);

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> dispose());
        topPanel.add(backButton);

        add(topPanel, BorderLayout.NORTH);

        JPanel resultPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        resultPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        distanceLabel = new JLabel("Distance: -");
        solarLabel = new JLabel("Solar Energy Contribution: -");
        fuelLabel = new JLabel("Fuel Required: -");

        resultPanel.add(distanceLabel);
        resultPanel.add(solarLabel);
        resultPanel.add(fuelLabel);

        add(resultPanel, BorderLayout.CENTER);

        calcButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateFuel();
            }
        });
    }

    private void initObjects() {
        // NASA Planet distances from Sun (km)
        objects.put("Mercury", new SpaceObject("Mercury", 57909227));
        objects.put("Venus", new SpaceObject("Venus", 108209475));
        objects.put("Earth", new SpaceObject("Earth", 149598262));
        objects.put("Mars", new SpaceObject("Mars", 227943824));
        objects.put("Jupiter", new SpaceObject("Jupiter", 778340821));
        objects.put("Saturn", new SpaceObject("Saturn", 1426666422));
        objects.put("Uranus", new SpaceObject("Uranus", 2870658186L));
        objects.put("Neptune", new SpaceObject("Neptune", 4498396441L));

        // Satellite altitudes from Earth's surface (km)
        double earthRadiusFromSun = 149598262; // Earth's orbital radius in km
        objects.put("ISS", new SpaceObject("ISS", earthRadiusFromSun + 408));
        objects.put("Hubble", new SpaceObject("Hubble", earthRadiusFromSun + 540));
        objects.put("GPS IIR-1", new SpaceObject("GPS IIR-1", earthRadiusFromSun + 20200));
        objects.put("INSAT-3DR", new SpaceObject("INSAT-3DR", earthRadiusFromSun + 35786));
        objects.put("Galileo-FOC FM15", new SpaceObject("Galileo-FOC FM15", earthRadiusFromSun + 23222));
    }

    private void calculateFuel() {
        String from = (String) fromCombo.getSelectedItem();
        String to = (String) toCombo.getSelectedItem();

        if (from.equals(to)) {
            JOptionPane.showMessageDialog(this, "Select two different objects!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double dist = Math.abs(objects.get(from).distanceFromSunKm - objects.get(to).distanceFromSunKm);

        // Solar energy contribution
        double solarPercent;
        if (Math.max(objects.get(from).distanceFromSunKm, objects.get(to).distanceFromSunKm) <= 227943824) {
            solarPercent = 30; // within Mars orbit
        } else {
            solarPercent = 10; // outer planets
        }

        double fuelRequired = dist * 0.05 * (1 - solarPercent / 100.0);

        distanceLabel.setText(String.format("Distance: %.2f million km", dist / 1_000_000));
        solarLabel.setText(String.format("Solar Energy Contribution: %.0f%%", solarPercent));
        fuelLabel.setText(String.format("Fuel Required: %.2f kg", fuelRequired));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FuelEfficiencyCalculator().setVisible(true);
        });
    }
}
