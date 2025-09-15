package StellarXProject;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SatelliteVisualizer extends JFrame {

    // Satellite data class (with latitude and longitude)
    static class Satellite {
        String name;
        double latitude;   // in degrees
        double longitude;  // in degrees

        Satellite(String name, double latitude, double longitude) {
            this.name = name;
            this.latitude = latitude;
            this.longitude = longitude;
        }
    }

    // Panel for drawing Earth + satellites
    class EarthPanel extends JPanel {
        private Image earthImage;
        private List<Satellite> satellites;

        EarthPanel() {
            // Load Earth image from resources folder
            earthImage = new ImageIcon(getClass().getResource("/earth_map.jpg")).getImage();

            // Example satellites with real-ish lat/long
            satellites = new ArrayList<>();
            satellites.add(new Satellite("ISS", 51.6, -129.8));       // Example: ISS
            satellites.add(new Satellite("Hubble", 28.5, -80.6));     // Hubble telescope
            satellites.add(new Satellite("GPS IIR-1", 55.0, 60.0));   // GPS satellite
            satellites.add(new Satellite("INSAT-3DR", 0.0, 82.0));    // Indian weather sat
            satellites.add(new Satellite("Galileo-FOC FM15", 45.0, 10.0)); // Galileo nav sat
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            int imgWidth = getWidth();
            int imgHeight = getHeight();

            // Draw Earth background
            g.drawImage(earthImage, 0, 0, imgWidth, imgHeight, this);

            // Draw satellites
            for (Satellite s : satellites) {
                Point p = latLongToPixel(s.latitude, s.longitude, imgWidth, imgHeight);

                g.setColor(Color.RED);
                g.fillOval(p.x - 5, p.y - 5, 10, 10); // satellite marker

                g.setColor(Color.WHITE);
                g.drawString(s.name, p.x + 8, p.y);
            }
        }

        // Convert latitude/longitude to pixel coordinates on the map
        private Point latLongToPixel(double lat, double lon, int imgWidth, int imgHeight) {
            int x = (int) ((lon + 180) * (imgWidth / 360.0));
            int y = (int) ((90 - lat) * (imgHeight / 180.0));
            return new Point(x, y);
        }
    }

    public SatelliteVisualizer() {
        setTitle("Satellite Visualization");
        //setSize(800, 600);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        add(new EarthPanel());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SatelliteVisualizer().setVisible(true);
        });
    }
}
