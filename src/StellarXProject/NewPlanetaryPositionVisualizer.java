package StellarXProject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.LinkedHashMap;
import java.util.Map;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;



public class NewPlanetaryPositionVisualizer extends JFrame implements ActionListener{


    JButton back;
    static class Planet {
        String name;
        double orbitalPeriodDays;
        double orbitalRadiusKm;
        double startingAngleDeg;

        Planet(String name, double orbitalPeriodDays, double orbitalRadiusKm, double startingAngleDeg) {
            this.name = name;
            this.orbitalPeriodDays = orbitalPeriodDays;
            this.orbitalRadiusKm = orbitalRadiusKm;
            this.startingAngleDeg = startingAngleDeg;
        }
    }

    private final Map<String, Planet> planets = new LinkedHashMap<>();
    private final LocalDate referenceDate = LocalDate.of(2000, 1, 1);

    private JTextField dateField;
    private JComboBox<String> planetACombo, planetBCombo;
    private JLabel distanceLabel;
    private OrbitPanel orbitPanel;
    private JTable planetTable;
    private DefaultTableModel tableModel;

    public NewPlanetaryPositionVisualizer() {
        setTitle("StellarX - Realistic Planetary Orbit Visualizer");
        //setSize(1200, 800);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        initPlanetData();

        // Left control panel
        JPanel controlPanel = new JPanel();
        controlPanel.setPreferredSize(new Dimension(300, 800));
        controlPanel.setLayout(new BoxLayout(controlPanel, BoxLayout.Y_AXIS));
        controlPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        controlPanel.add(new JLabel("Enter date (yyyy-MM-dd):"));
        dateField = new JTextField(LocalDate.now().toString(), 15);
        controlPanel.add(dateField);

        JButton drawButton = new JButton("Draw Orbits");
        controlPanel.add(drawButton);

        controlPanel.add(Box.createVerticalStrut(15));
        controlPanel.add(new JLabel("Planet A:"));
        planetACombo = new JComboBox<>(planets.keySet().toArray(new String[0]));
        controlPanel.add(planetACombo);

        controlPanel.add(new JLabel("Planet B:"));
        planetBCombo = new JComboBox<>(planets.keySet().toArray(new String[0]));
        controlPanel.add(planetBCombo);

        JButton distButton = new JButton("Compute Distance");
        controlPanel.add(distButton);

        distanceLabel = new JLabel("Distance: -");
        controlPanel.add(distanceLabel);

        controlPanel.add(Box.createVerticalStrut(20));
        controlPanel.add(new JLabel("Planet Data Table:"));

        // Table setup
        /*tableModel = new DefaultTableModel(new Object[]{"Planet", "Angle (°)", "Distance from Sun (M km)"}, 0);
        planetTable = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(planetTable);
        tableScroll.setPreferredSize(new Dimension(280, 300));
        //tableScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        controlPanel.add(tableScroll);
        add(controlPanel, BorderLayout.WEST);*/

        // Table setup
        tableModel = new DefaultTableModel(
                new Object[]{"Planet", "Angle (°)", "Distance from Sun (M km)"}, 0
        );
        planetTable = new JTable(tableModel);
        // Prevent column reordering
        planetTable.getTableHeader().setReorderingAllowed(false);
        // Turn off auto-resize so we can control widths
        planetTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        // Set preferred widths so last column is fully visible
        planetTable.getColumnModel().getColumn(0).setPreferredWidth(80);   // Planet
        planetTable.getColumnModel().getColumn(1).setPreferredWidth(70);   // Angle
        planetTable.getColumnModel().getColumn(2).setPreferredWidth(160);  // Distance from Sun
        // Wrap table in scroll pane with horizontal scrolling
        JScrollPane tableScroll = new JScrollPane(
                planetTable,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );
        tableScroll.setPreferredSize(new Dimension(300, 300)); // slightly wider panel
        controlPanel.add(tableScroll);
        add(controlPanel, BorderLayout.WEST);


        // Orbit drawing panel
        orbitPanel = new OrbitPanel();
        add(orbitPanel, BorderLayout.CENTER);

        // Event listeners
        drawButton.addActionListener(e -> {
            orbitPanel.repaint();
            updatePlanetTable();
        });

        distButton.addActionListener(e -> {
            try {
                LocalDate date = LocalDate.parse(dateField.getText().trim());
                String pA = (String) planetACombo.getSelectedItem();
                String pB = (String) planetBCombo.getSelectedItem();
                if (pA != null && pB != null && !pA.equals(pB)) {
                    double dist = computePlanetDistance(planets.get(pA), planets.get(pB), date);
                    distanceLabel.setText(String.format("Distance: %.0f km", dist));
                } else {
                    distanceLabel.setText("Select two different planets.");
                }
            } catch (Exception ex) {
                distanceLabel.setText("Invalid date format.");
            }
        });

        //Adding button to go back
        /*back = new JButton("Back");
        back.setBounds(220, 430, 100, 25);
        back.setForeground(new Color(255 , 209 , 220 ));
        back.setFont(new Font("CENTURY GOTHIC" , Font.BOLD, 14));
        back.setBackground(Color.DARK_GRAY);
        back.addActionListener(this);
        //create.setBorder(new LineBorder(new Color(170, 51 ,106)));
        add(back);*/
        // Adding button to go back (put inside controlPanel)
        back = new JButton("Back");
        back.setForeground(new Color(224, 189, 248, 205));
        back.setFont(new Font("CENTURY GOTHIC" , Font.BOLD, 20));
        back.setBackground(Color.DARK_GRAY);
        back.addActionListener(this);

// Add some spacing before the button so it doesn't touch the table
        controlPanel.add(Box.createVerticalStrut(15));
        controlPanel.add(back);

        // Initialize table
        updatePlanetTable();
    }

    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==back){
            setVisible(false);
        }
    }

    private void initPlanetData() {
        planets.put("Mercury", new Planet("Mercury", 87.969, 57.9e6, 252.25));
        planets.put("Venus", new Planet("Venus", 224.701, 108.2e6, 181.98));
        planets.put("Earth", new Planet("Earth", 365.256, 149.6e6, 100.46));
        planets.put("Mars", new Planet("Mars", 686.980, 227.9e6, 355.45));
        planets.put("Jupiter", new Planet("Jupiter", 4332.589, 778.5e6, 34.40));
        planets.put("Saturn", new Planet("Saturn", 10759.22, 1.43e9, 50.08));
        planets.put("Uranus", new Planet("Uranus", 30685.4, 2.87e9, 314.20));
        planets.put("Neptune", new Planet("Neptune", 60189.0, 4.50e9, 304.22));
    }

    private double computePlanetAngleDeg(Planet p, LocalDate targetDate) {
        long daysElapsed = ChronoUnit.DAYS.between(referenceDate, targetDate);
        double period = p.orbitalPeriodDays;
        double daysIntoOrbit = daysElapsed - Math.floor(daysElapsed / period) * period;
        if (daysIntoOrbit < 0) daysIntoOrbit += period;
        double fraction = daysIntoOrbit / period;
        double angle = (p.startingAngleDeg + fraction * 360.0) % 360.0;
        if (angle < 0) angle += 360.0;
        return angle;
    }

    private double computePlanetDistance(Planet p1, Planet p2, LocalDate date) {
        double ang1 = computePlanetAngleDeg(p1, date);
        double ang2 = computePlanetAngleDeg(p2, date);
        double diff = Math.abs(ang1 - ang2);
        if (diff > 180) diff = 360 - diff;
        double rad = Math.toRadians(diff);
        return Math.sqrt(p1.orbitalRadiusKm * p1.orbitalRadiusKm
                + p2.orbitalRadiusKm * p2.orbitalRadiusKm
                - 2 * p1.orbitalRadiusKm * p2.orbitalRadiusKm * Math.cos(rad));
    }

    private void updatePlanetTable() {
        tableModel.setRowCount(0);
        LocalDate date;
        try {
            date = LocalDate.parse(dateField.getText().trim());
        } catch (Exception e) {
            date = LocalDate.now();
        }
        for (Planet p : planets.values()) {
            double angle = computePlanetAngleDeg(p, date);
            tableModel.addRow(new Object[]{p.name, String.format("%.1f", angle), String.format("%.1f", p.orbitalRadiusKm / 1_000_000)});
        }
    }

    class OrbitPanel extends JPanel {
        private final String[] planetImages = {
                "mercury.png", "venus.png", "earth.png", "mars.png",
                "jupiter.png", "saturn1.png", "uranus.png", "neptune1.png"
        };

        private final Color[] orbitColors = {
                new Color(255, 255, 255, 60), new Color(255, 215, 0, 60),
                new Color(173, 216, 230, 60), new Color(255, 99, 71, 60),
                new Color(255, 165, 0, 60), new Color(255, 192, 203, 60),
                new Color(144, 238, 144, 60), new Color(100, 149, 237, 60)
        };

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

            // Draw background image
            g2.drawImage(new ImageIcon(getClass().getResource("/space_background.jpg")).getImage(),
                    0, 0, getWidth(), getHeight(), this);

            int w = getWidth();
            int h = getHeight();
            double cx = w / 2.0;
            double cy = h / 2.0;

            double maxOrbitKm = planets.values().stream().mapToDouble(p -> p.orbitalRadiusKm).max().orElse(4.5e9);
            double maxDrawRadius = Math.min(w, h) * 0.42;
            double k = maxDrawRadius / Math.sqrt(maxOrbitKm);

            LocalDate date;
            try {
                date = LocalDate.parse(dateField.getText().trim());
            } catch (Exception e) {
                date = LocalDate.now();
            }

            int colorIdx = 0;
            int imgIdx = 0;

            for (Planet p : planets.values()) {
                double drawR = Math.sqrt(p.orbitalRadiusKm) * k;

                // Orbit glow
                g2.setColor(orbitColors[colorIdx % orbitColors.length]);
                g2.setStroke(new BasicStroke(2));
                g2.drawOval((int) (cx - drawR), (int) (cy - drawR), (int) (2 * drawR), (int) (2 * drawR));

                // Position
                double angleDeg = computePlanetAngleDeg(p, date);
                double angleRad = Math.toRadians(angleDeg);
                double px = cx + drawR * Math.cos(angleRad);
                double py = cy + drawR * Math.sin(angleRad);

                // Planet image
                Image planetImg = new ImageIcon(getClass().getResource("/" + planetImages[imgIdx % planetImages.length])).getImage();
                int planetSize = (imgIdx < 4) ? 20 : 30; // bigger for gas giants
                g2.drawImage(planetImg, (int) (px - planetSize / 2), (int) (py - planetSize / 2), planetSize, planetSize, this);

                // Label
                //g2.setColor(Color.WHITE);
                //g2.drawString(p.name + String.format(" (%.1f°)", angleDeg), (int) (px + planetSize / 2 + 4), (int) (py));

                g2.setColor(Color.BLACK);
                g2.drawString(p.name + String.format(" (%.1f°)", angleDeg), (int) (px + planetSize / 2 + 5), (int) (py + 12));
                g2.setColor(Color.WHITE);
                g2.drawString(p.name + String.format(" (%.1f°)", angleDeg), (int) (px + planetSize / 2 + 4), (int) (py + 11));


                colorIdx++;
                imgIdx++;
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            NewPlanetaryPositionVisualizer frame = new NewPlanetaryPositionVisualizer();
            frame.setVisible(true);
        });
    }
}

