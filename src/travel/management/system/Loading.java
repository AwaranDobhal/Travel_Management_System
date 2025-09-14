package travel.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Loading extends JFrame implements ActionListener 
{
    private JProgressBar progressBar;
    private Timer timer;
    private int progress = 0;
    private String username;
    
    public Loading(String username) 
    {
    	this.username = username;
    	
        setTitle("Travel Management System - Loading");
        setSize(1920, 1080);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setLayout(null);
        
        ImageIcon bgIcon = new ImageIcon(ClassLoader.getSystemResource("images/loadingbg.jpeg"));
        Image bgImage = bgIcon.getImage().getScaledInstance(1920, 1080, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(bgImage));
        background.setBounds(0, 0, 1920, 1080);
        add(background);

        JLabel welcomeLabel = new JLabel("Welcome To Travel Management System");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 48));
        welcomeLabel.setForeground(new Color(255, 100, 0));
        welcomeLabel.setBounds(360, 280, 800, 80); 
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        background.add(welcomeLabel);

        JLabel loadingLabel = new JLabel("Loading, please wait...");
        loadingLabel.setFont(new Font("Segoe UI", Font.PLAIN, 28));
        loadingLabel.setForeground(new Color(20, 50, 255)); 
        loadingLabel.setBounds(760, 650, 400, 40);
        loadingLabel.setHorizontalAlignment(SwingConstants.CENTER);
        background.add(loadingLabel);

        progressBar = new JProgressBar();
        progressBar.setBounds(440, 420, 600, 40);
        progressBar.setStringPainted(true);
        progressBar.setFont(new Font("Segoe UI", Font.BOLD, 20));
        progressBar.setForeground(new Color(0, 153, 255));
        progressBar.setBackground(new Color(255, 255, 255, 180));
        progressBar.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255), 2));
        background.add(progressBar);

        timer = new Timer(30, this);
        timer.start();

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) 
    {
        progress++;
        progressBar.setValue(progress);

        if(progress >= 100) 
        {
            timer.stop();
            setVisible(false);
            new Dashboard(username).setVisible(true);
        }
    }

    public static void main(String[] args) 
    {
        new Loading("AwaranDobhal");
    }
}