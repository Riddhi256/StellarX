package StellarXProject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/**
 * SatelliteMapEditor
 *
 * - Enter satellite name, latitude, longitude -> Add Satellite
 * - Satellites are plotted on an equirectangular earth_map.jpg
 * - Left panel shows a list; you can remove selected satellites
 *
 * Projection assumption: earth_map.jpg is equirectangular (plate carrée).
 */
public class NewSatelliteVisualizer extends JFrame {

    // Simple data holder
    static class Satellite {
        String name;
        double lat;   // degrees
        double lon;   // degrees

        Satellite(String name, double lat, double lon) {
            this.name = name;
            this.lat = lat;
            this.lon = lon;
        }

        @Override
        public String toString() {
            return name + String.format(" (%.3f°, %.3f°)", lat, lon);
        }
    }

    private final DefaultListModel<Satellite> satelliteListModel = new DefaultListModel<>();
    private final JList<Satellite> satelliteJList = new JList<>(satelliteListModel);

    private final JTextField nameField = new JTextField(15);
    private final JTextField latField = new JTextField(7);
    private final JTextField lonField = new JTextField(7);

    private final EarthPanel earthPanel = new EarthPanel();

    public NewSatelliteVisualizer() {
        super("Satellite Map Editor");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setSize(1100, 720);
        setLocationRelativeTo(null);

        // Left control panel
        JPanel left = new JPanel();
        left.setLayout(new BorderLayout());
        left.setPreferredSize(new Dimension(340, 0));

        // Top: input form
        JPanel form = new JPanel();
        form.setBorder(BorderFactory.createTitledBorder("Add Satellite"));
        form.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0; c.gridy = 0; form.add(new JLabel("Name:"), c);
        c.gridx = 1; c.gridy = 0; form.add(nameField, c);

        c.gridx = 0; c.gridy = 1; form.add(new JLabel("Latitude:"), c);
        c.gridx = 1; c.gridy = 1; form.add(latField, c);

        c.gridx = 0; c.gridy = 2; form.add(new JLabel("Longitude:"), c);
        c.gridx = 1; c.gridy = 2; form.add(lonField, c);

        JButton addBtn = new JButton("Add Satellite");
        c.gridx = 0; c.gridy = 3; c.gridwidth = 2; c.anchor = GridBagConstraints.CENTER;
        form.add(addBtn, c);

        left.add(form, BorderLayout.NORTH);

        // Middle: list of satellites
        satelliteJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane listScroll = new JScrollPane(satelliteJList);
        listScroll.setBorder(BorderFactory.createTitledBorder("Satellites"));
        left.add(listScroll, BorderLayout.CENTER);

        // Bottom: remove button & instructions
        JPanel bottom = new JPanel(new BorderLayout());
        JButton removeBtn = new JButton("Remove Selected");
        bottom.add(removeBtn, BorderLayout.NORTH);
        JTextArea info = new JTextArea("Enter lat in [-90, 90], lon in [-180, 180].\nUse an equirectangular earth_map.jpg in resources.");
        info.setLineWrap(true);
        info.setWrapStyleWord(true);
        info.setEditable(false);
        info.setOpaque(false);
        bottom.add(info, BorderLayout.CENTER);
        left.add(bottom, BorderLayout.SOUTH);

        add(left, BorderLayout.WEST);

        // Center: earth drawing panel
        add(earthPanel, BorderLayout.CENTER);

        // Button behavior: Add
        addBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String latStr = latField.getText().trim();
            String lonStr = lonField.getText().trim();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a satellite name.", "Input error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            double lat, lon;
            try {
                lat = Double.parseDouble(latStr);
                lon = Double.parseDouble(lonStr);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Latitude and Longitude must be numbers.", "Input error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (lat < -90 || lat > 90) {
                JOptionPane.showMessageDialog(this, "Latitude must be between -90 and 90.", "Input error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (lon < -180 || lon > 180) {
                JOptionPane.showMessageDialog(this, "Longitude must be between -180 and 180.", "Input error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Satellite s = new Satellite(name, lat, lon);
            satelliteListModel.addElement(s);
            earthPanel.repaint();

            // Clear fields
            nameField.setText("");
            latField.setText("");
            lonField.setText("");
            nameField.requestFocus();
        });

        // Remove selected
        removeBtn.addActionListener(e -> {
            int idx = satelliteJList.getSelectedIndex();
            if (idx >= 0) {
                satelliteListModel.remove(idx);
                earthPanel.repaint();
            } else {
                JOptionPane.showMessageDialog(this, "Select a satellite to remove.", "Remove", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Double-click list to center view (optional enhancement)
        satelliteJList.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    Satellite s = satelliteJList.getSelectedValue();
                    if (s != null) {
                        earthPanel.centerOnLatLon(s.lat, s.lon);
                    }
                }
            }
        });

        // show frame
        setVisible(true);
    }

    /**
     * Panel that draws the Earth map and satellite markers.
     * - Loads earth_map.jpg from classpath root (/earth_map.jpg)
     */
    class EarthPanel extends JPanel {
        private Image earthImage;
        private double viewOffsetX = 0; // reserved if you want panning later
        private double viewOffsetY = 0;

        EarthPanel() {
            // load image resource
            URL url = getClass().getResource("/earth_map.jpg");
            if (url != null) {
                earthImage = new ImageIcon(url).getImage();
            } else {
                earthImage = null;
                System.err.println("Warning: earth_map.jpg not found on classpath. Place it in src/resources/ or in classpath root.");
            }

            // simple mouse wheel zoom example (optional)
            addMouseWheelListener(e -> {
                // placeholder - no zoom implemented now
            });
        }

        // Optionally move view so a lat/lon is more centered (very simple)
        public void centerOnLatLon(double lat, double lon) {
            // Not implemented: would require pan/zoom. For now just flash the marker by repaint.
            repaint();
            Toolkit.getDefaultToolkit().beep();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            int w = getWidth();
            int h = getHeight();

            // fill background if image missing
            if (earthImage == null) {
                g.setColor(Color.BLACK);
                g.fillRect(0,0,w,h);
                g.setColor(Color.WHITE);
                g.drawString("earth_map.jpg not found (place it on classpath as /earth_map.jpg)", 20, 20);
                return;
            }

            // draw the earth image scaled to panel
            g.drawImage(earthImage, 0, 0, w, h, this);

            // draw each satellite
            for (int i = 0; i < satelliteListModel.size(); i++) {
                Satellite s = satelliteListModel.get(i);
                Point p = latLonToPixel(s.lat, s.lon, w, h);

                // marker (circle with outline)
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // white outline for visibility
                g2.setColor(Color.WHITE);
                g2.fillOval(p.x - 6, p.y - 6, 12, 12);

                g2.setColor(Color.RED);
                g2.fillOval(p.x - 4, p.y - 4, 8, 8);

                // draw label with black shadow then white text for readability
                String label = s.name;
                int labelX = p.x + 10;
                int labelY = p.y + 5;
                g2.setColor(Color.BLACK);
                g2.drawString(label, labelX + 1, labelY + 1);
                g2.setColor(Color.WHITE);
                g2.drawString(label, labelX, labelY);

                g2.dispose();
            }
        }

        // Map lat/lon to pixel coordinates assuming equirectangular projection
        private Point latLonToPixel(double lat, double lon, int imgWidth, int imgHeight) {
            // normalize
            double x = (lon + 180.0) * (imgWidth / 360.0);
            double y = (90.0 - lat) * (imgHeight / 180.0);
            // clamp
            int ix = (int) Math.round(x);
            int iy = (int) Math.round(y);
            ix = Math.max(0, Math.min(imgWidth - 1, ix));
            iy = Math.max(0, Math.min(imgHeight - 1, iy));
            return new Point(ix, iy);
        }
    }

    public static void main(String[] args) {
        // Launch on EDT
        SwingUtilities.invokeLater(() -> new NewSatelliteVisualizer());
    }
}
