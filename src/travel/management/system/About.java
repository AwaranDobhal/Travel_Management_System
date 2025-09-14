package travel.management.system;
import javax.swing.*;
import java.awt.*;

public class About extends JFrame 
{
	JButton btnBack;
    public About() 
    {
        setTitle("Travel Management System - About");
        setSize(1920, 1080);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("images/aboutbg.jpeg"));
        Image i2 = i1.getImage().getScaledInstance(1920, 1080, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel background = new JLabel(i3);
        background.setBounds(0, 0, 1920, 1080);
        add(background);

        JPanel overlay = new JPanel();
        overlay.setLayout(null);
        overlay.setBackground(new Color(0, 0, 0, 120));
        overlay.setBounds(100, 100, 1000, 600);
        background.add(overlay);

        JLabel title = new JLabel("Travel Management System");
        title.setFont(new Font("Tahoma", Font.BOLD, 46));
        title.setForeground(new Color(255, 215, 0));
        title.setBounds(50, 30, 800, 57);
        overlay.add(title);

        JTextArea aboutText = new JTextArea(
            "Welcome to the Travel Management System!\n\n" +
            "This application is designed to simplify and enhance your travel planning experience. " +
            "From booking hotels and flights to managing itineraries and exploring destinations, " +
            "our system offers a seamless interface for both travelers and administrators.\n\n" +
            "Key Features:\n" +
            "• User-friendly booking interface\n" +
            "• Real-time itinerary updates\n" +
            "• Admin dashboard for managing packages\n" +
            "• Secure login and data handling\n\n" +
            "Crafted with care using Java Swing, this project emphasizes clarity, responsiveness, and visual harmony."
        );
        aboutText.setFont(new Font("Tahoma", Font.PLAIN, 24));
        aboutText.setForeground(Color.WHITE);
        aboutText.setOpaque(false);
        aboutText.setEditable(false);
        aboutText.setLineWrap(true);
        aboutText.setWrapStyleWord(true);
        aboutText.setBounds(50, 100, 800, 450);
        overlay.add(aboutText);
        
        btnBack = new JButton("Back");
        btnBack.setBounds(800, 520, 120, 40);
        btnBack.setBackground(new Color(70, 70, 70));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Tahoma", Font.BOLD, 18));
        btnBack.setFocusPainted(false);
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBack.addActionListener(e -> setVisible(false));
        overlay.add(btnBack);

        setVisible(true);
    }

    public static void main(String[] args) 
    {
        new About();
    }
}