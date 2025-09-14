package travel.management.system;
import javax.swing.*;
import java.awt.*;

public class CheckPackage extends JFrame 
{
    public CheckPackage() 
    {
        setTitle("Travel Management System - Check Packages");
        setSize(1920, 1080);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setLayout(null);

        JPanel header = new JPanel();
        header.setBounds(0, 0, 1920, 80);
        header.setBackground(new Color(0, 128, 128));
        header.setLayout(null);
        add(header);

        JLabel lblTitle = new JLabel("Check Packages");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 36));
        lblTitle.setBounds(50, 20, 500, 40);
        header.add(lblTitle);

        JPanel mainContent = new JPanel();
        mainContent.setBounds(0, 80, 1920, 1000);
        mainContent.setLayout(new BorderLayout());
        add(mainContent);

        JTabbedPane packageTabs = new JTabbedPane();
        packageTabs.setBackground(new Color(245, 250, 255));
        mainContent.add(packageTabs, BorderLayout.CENTER);

        packageTabs.addTab("BRONZE PACKAGE", createPackagePanel("BRONZE", "package1.jpeg", new String[]{
            "6 Days and 7 Nights", "Airport Transfers", "Half-Day City Tour", "Free Wi-Fi",
            "Accommodation in a 3-star hotel", "Breakfast and Dinner included", "Rs 12000/-"
        }, new Color(139, 69, 19)));

        packageTabs.addTab("SILVER PACKAGE", createPackagePanel("SILVER", "package2.jpeg", new String[]{
            "7 Days and 8 Nights", "Return Airfare", "Full-Day City Tour", "Free Wi-Fi",
            "Accommodation in a 4-star hotel", "All Meals included", "Sightseeing activities", "Rs 25000/-"
        }, new Color(192, 192, 192)));

        packageTabs.addTab("GOLD PACKAGE", createPackagePanel("GOLD", "package3.jpeg", new String[]{
            "10 Days and 11 Nights", "First Class Return Airfare", "Private City Tour with Guide", "Free Wi-Fi",
            "Accommodation in a 5-star hotel", "All Meals and Drinks included", "Exclusive activities and experiences", "Rs 50000/-"
        }, new Color(211, 175, 55)));

        packageTabs.addTab("← BACK TO DASHBOARD", new JPanel());
        packageTabs.addChangeListener(e -> {
            int selectedIndex = packageTabs.getSelectedIndex();
            String selectedTitle = packageTabs.getTitleAt(selectedIndex);
            if("← BACK TO DASHBOARD".equals(selectedTitle)) 
            {
                setVisible(false);
            }
        });

        setVisible(true);
    }

    private JPanel createPackagePanel(String packageName, String imageFileName, String[] details, Color titleBarColor) 
    {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        JLayeredPane layeredPane = new JLayeredPane();
        panel.add(layeredPane, BorderLayout.CENTER);

        JLabel imageLabel = new JLabel();
        ImageIcon packageIcon = new ImageIcon(ClassLoader.getSystemResource("images/" + imageFileName));
        Image scaledImage = packageIcon.getImage().getScaledInstance(1000, 700, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(scaledImage));
        imageLabel.setBounds(600, 0, 1000, 700);
        layeredPane.add(imageLabel, JLayeredPane.DEFAULT_LAYER);

        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new BoxLayout(detailsPanel, BoxLayout.Y_AXIS));
        detailsPanel.setBackground(new Color(189, 213, 231));
        detailsPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 2));
        detailsPanel.setBounds(0, 0, 600, 700);
        layeredPane.add(detailsPanel, JLayeredPane.PALETTE_LAYER);

        JPanel titleBar = new JPanel(new FlowLayout(FlowLayout.CENTER));
        titleBar.setBackground(titleBarColor);
        titleBar.setPreferredSize(new Dimension(600, 70));

        JLabel pkgTitle = new JLabel(packageName + " PACKAGE");
        pkgTitle.setFont(new Font("Tahoma", Font.BOLD, 36));
        pkgTitle.setForeground(Color.WHITE);
        titleBar.add(pkgTitle);
        detailsPanel.add(titleBar);

        JPanel detailsListPanel = new JPanel(new GridBagLayout());
        detailsListPanel.setBackground(detailsPanel.getBackground());
        detailsListPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        for(int i = 0; i < details.length; i++) 
        {
            detailsListPanel.add(createDetailItem(details[i], i), gbc);
            gbc.gridy++;
        }
        detailsPanel.add(detailsListPanel);
        return panel;
    }

    private JPanel createDetailItem(String text, int index) 
    {
        JPanel itemPanel = new JPanel(new BorderLayout());
        itemPanel.setBackground(index % 2 == 0 ? new Color(220, 235, 250) : new Color(200, 220, 240));
        itemPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel symbolLabel = new JLabel("\u2605");
        symbolLabel.setFont(new Font("Dialog", Font.PLAIN, 24));
        symbolLabel.setForeground(new Color(255, 153, 0));

        JLabel detailLabel = new JLabel("<html><b>" + text + "</b></html>");
        detailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 22));
        detailLabel.setForeground(new Color(40, 40, 40));

        itemPanel.add(symbolLabel, BorderLayout.WEST);
        itemPanel.add(detailLabel, BorderLayout.CENTER);

        return itemPanel;
    }

    public static void main(String[] args) 
    {
        new CheckPackage();
    }
}