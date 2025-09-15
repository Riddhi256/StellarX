package StellarXProject;

import javax.swing.*;
import java.awt.*;

public class Loading extends JFrame implements Runnable {
    Thread t;
    JProgressBar bar;
    String username;

    public void run() {
        try {
            for (int i = 1; i <= 101; i++) {
                int max = bar.getMaximum();
                int value = bar.getValue();

                if (value < max) {
                    bar.setValue(bar.getValue() + 1);
                } else {
                    setVisible(false);
                    new Dashboard(username);
                }
                Thread.sleep(50);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    Loading(String username) {
        this.username = username;
        t = new Thread(this);

        // Frame setup
        setBounds(500, 200, 650, 400);
        getContentPane().setBackground(new Color(245, 245, 250)); // soft off-white with a hint of blue
        setLayout(null);

        // Title - subtle space feel
        JLabel text = new JLabel("StellarX Launch");
        text.setBounds(50, 20, 600, 40);
        text.setForeground(new Color(79, 55, 139)); // muted purple
        text.setFont(new Font("Century Gothic", Font.BOLD, 32));
        add(text);

        // Progress bar
        bar = new JProgressBar();
        bar.setBounds(150, 120, 350, 35);
        bar.setForeground(new Color(128, 119, 106)); // gold accent
        bar.setBackground(new Color(230, 230, 250)); // lavender tint
        bar.setStringPainted(true);
        bar.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        bar.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 220), 2));
        add(bar);

        // Loading label
        JLabel loading = new JLabel("Preparing for launch...");
        loading.setBounds(210, 160, 400, 30);
        loading.setForeground(new Color(79, 55, 139));
        loading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        add(loading);

        // Username label
        JLabel lblusername = new JLabel("Welcome, Commander " + username);
        lblusername.setBounds(120, 310, 500, 40);
        lblusername.setForeground(new Color(54, 69, 79)); // dark slate gray
        lblusername.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        add(lblusername);

        // Optional icon (small rocket or planet) in corner
        // JLabel icon = new JLabel(new ImageIcon("rocket_icon.png"));
        // icon.setBounds(500, 20, 64, 64);
        // add(icon);

        t.start();
        setVisible(true);
    }

    public static void main(String[] arg) {
        new Loading("");
    }
}
