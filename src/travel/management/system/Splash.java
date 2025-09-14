package travel.management.system;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Splash extends JFrame implements Runnable 
{
    Thread thread;                       // Declaring the thread

    public Splash() 
    {
        setTitle("Travel Management System - Splash");
        ImageIcon icon1 = new ImageIcon(ClassLoader.getSystemResource("images/splash.jpeg"));
        Image icon = icon1.getImage().getScaledInstance(1920, 1080, Image.SCALE_SMOOTH);       
        ImageIcon icon2 = new ImageIcon(icon);
        JLabel image = new JLabel(icon2);
        add(image);

        setSize(1920, 1080);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);              // Center the window on screen
        setVisible(true);

        thread = new Thread(this);        // Creating thread object
        thread.start();               // Calls run method as multithreaded way
    }

    public void run() 
    {
        try 
        {
            Thread.sleep(5000);
            new Login();
            setVisible(false);
        } 
        catch(Exception e) 
        {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) 
    {
        new Splash();
    }
}