package travel.management.system;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Dashboard extends JFrame 
{
	String username;
    public Dashboard(String username) 
    {
    	setTitle("Travel Management System - Dashboard");
        setSize(1920, 1080);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("images/dashboardbg.jpeg"));
        Image i2 = i1.getImage().getScaledInstance(1920, 1080, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel background = new JLabel(i3);
        background.setBounds(0, 0, 1920, 1080);
        add(background);
        JLabel title = new JLabel("Travel Management System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Tahoma", Font.BOLD, 50));
        title.setBounds(500, 60, 1200, 80);
        background.add(title);
        
        this.username = username;

        JLabel status = new JLabel(" Welcome,"+username);
        status.setForeground(Color.ORANGE);
        status.setFont(new Font("Tahoma", Font.PLAIN, 28));
        status.setBounds(1080, 700, 300, 30);
        background.add(status);

        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBounds(20, 0, 250, 1080);
        menuPanel.setBackground(new Color(0, 0, 0, 100));
        background.add(menuPanel);

		addMenuSection(menuPanel, "CUSTOMER", Color.GREEN,
            new String[]{"ADD CUSTOMER", "UPDATE CUSTOMER DETAIL", "VIEW CUSTOMER DETAILS", "DELETE CUSTOMER DETAILS"},
            new ActionListener[]{
            		e -> new AddCustomer(username).setVisible(true),
                    e -> new UpdateCustomer(username).setVisible(true),
                    e -> new ViewCustomer(username).setVisible(true),
                    e -> new DeleteCustomer(username).setVisible(true)
            });

        addMenuSection(menuPanel, "PACKAGES", Color.RED,
            new String[]{"CHECK PACKAGE", "BOOK PACKAGE", "VIEW PACKAGE"},
            new ActionListener[]{
            		 e -> new CheckPackage().setVisible(true),
                     e -> new BookPackage(username).setVisible(true),
                     e -> new ViewPackage(username).setVisible(true)
            });

        addMenuSection(menuPanel, "HOTELS", Color.GREEN,
            new String[]{"BOOK HOTELS", "VIEW HOTELS", "VIEW BOOKED HOTEL"},
            new ActionListener[]{
            		e -> new BookHotel(username).setVisible(true),
            		e -> new ViewHotels(username).setVisible(true), 
            		e -> new ViewBookedHotel(username).setVisible(true), 
            		});

        addMenuSection(menuPanel, "DESTINATIONS", Color.RED,
            new String[]{"DESTINATIONS"},
            new ActionListener[]{
            		e -> new Destinations().setVisible(true)
            	});

        addMenuSection(menuPanel, "PAYMENT", Color.GREEN,
            new String[]{"MAKE PAYMENT"},
            new ActionListener[]{
            		e -> new Payment("username").setVisible(true)
            	});

        addMenuSection(menuPanel, "UTILITY", Color.RED,
            new String[]{"NOTEPAD", "CALCULATOR"},
            new ActionListener[]{
                e -> launchApp("notepad.exe"),
                e -> launchApp("calc.exe")
            	});

        addMenuSection(menuPanel, "ABOUT", Color.GREEN,
            new String[]{"ABOUT"},
            new ActionListener[]{
            		e -> new About().setVisible(true)
            	});
        
        setVisible(true);
    }
    
    private void addMenuSection(JPanel panel, String title, Color color, String[] items, ActionListener[] actions) 
    {
        panel.add(Box.createVerticalStrut(14));

        JLabel sectionLabel = new JLabel(title);
        sectionLabel.setForeground(color);
        sectionLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
        sectionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(sectionLabel);

        for(int i=0;i<items.length;i++) 
        {
            JButton button = new JButton(items[i]);
            button.setMaximumSize(new Dimension(220, 30));
            button.setAlignmentX(Component.LEFT_ALIGNMENT);
            button.addActionListener(actions[i]);
            panel.add(Box.createVerticalStrut(2));
            panel.add(button);
        }

        panel.add(Box.createVerticalStrut(6));
    }

    private void launchApp(String command) 
    {
        try 
        {
            Runtime.getRuntime().exec(command);
        } 
        catch(Exception e) 
        {
            JOptionPane.showMessageDialog(this, "Unable to launch: " + command);
        }
    }

    public static void main(String[] args) 
    {
        new Dashboard("AwaranDobhal");
    }
}