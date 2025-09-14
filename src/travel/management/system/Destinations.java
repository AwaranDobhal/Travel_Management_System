package travel.management.system;
import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class Destinations extends JFrame 
{

    private final String[] imagePaths = {
        "images/destination1.jpeg", "images/destination2.jpeg", "images/destination3.jpeg",
        "images/destination4.jpg", "images/destination5.jpg", "images/destination6.jpg",
        "images/destination7.jpeg", "images/destination8.jpeg", "images/destination9.jpeg",
        "images/destination10.jpeg"
    };

    private JPanel imagePanel;
    private CardLayout cardLayout;
    private Timer slideshowTimer;

    public Destinations() 
    {
        setTitle("Travel Management System - Destinations");
        setSize(1920, 1080);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setLayout(null);

        JPanel contentPane = new JPanel(new BorderLayout());
        contentPane.setBackground(new Color(245, 245, 245));
        setContentPane(contentPane);

        JPanel header = new JPanel(new BorderLayout());
        header.setPreferredSize(new Dimension(1920, 100));
        header.setBackground(new Color(0, 102, 204));
        header.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 50));
        contentPane.add(header, BorderLayout.NORTH);

        JLabel lblTitle = new JLabel("Explore Dream Destinations");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 48));
        header.add(lblTitle, BorderLayout.CENTER);

        cardLayout = new CardLayout();
        imagePanel = new JPanel(cardLayout);
        imagePanel.setBackground(new Color(220, 220, 220));
        imagePanel.setBorder(BorderFactory.createLineBorder(new Color(105, 105, 105), 2, true));
        contentPane.add(imagePanel, BorderLayout.CENTER);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        footer.setPreferredSize(new Dimension(1920, 80));
        footer.setBackground(new Color(150, 150, 245));
        contentPane.add(footer, BorderLayout.SOUTH);

        JButton btnBack = new JButton("Back To Dashboard");
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 24));
        btnBack.setBackground(new Color(46, 139, 87));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusPainted(false);
        btnBack.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(34, 114, 65), 2),
            BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        btnBack.addActionListener(e -> {
            stopSlideshow();
            dispose();
        });
        footer.add(btnBack);

        JLabel loadingLabel = new JLabel("Loading Images... Please Wait.", SwingConstants.CENTER);
        loadingLabel.setFont(new Font("Arial", Font.BOLD, 48));
        loadingLabel.setForeground(new Color(220, 0, 50));
        imagePanel.add(loadingLabel, "loading");
        cardLayout.show(imagePanel, "loading");

        loadImagesInBackground();
    }

    private void loadImagesInBackground() 
    {
        new SwingWorker<List<JLabel>, Void>() {
            @Override
            protected List<JLabel> doInBackground() {
                List<JLabel> labels = new ArrayList<>();
                for (String path : imagePaths) {
                    URL imageUrl = ClassLoader.getSystemResource(path);
                    JLabel label;
                    if (imageUrl != null) {
                        ImageIcon icon = new ImageIcon(imageUrl);
                        Image scaled = icon.getImage().getScaledInstance(1600, 700, Image.SCALE_SMOOTH);
                        label = new JLabel(new ImageIcon(scaled));
                    } else {
                        label = new JLabel("Image not found: " + path);
                        label.setFont(new Font("Segoe UI", Font.BOLD, 24));
                        label.setForeground(new Color(139, 0, 0));
                        label.setHorizontalAlignment(SwingConstants.CENTER);
                    }
                    labels.add(label);
                }
                return labels;
            }

            @Override
            protected void done() 
            {
                try 
                {
                    List<JLabel> loadedLabels = get();
                    imagePanel.removeAll();
                    for (JLabel label : loadedLabels) {
                        imagePanel.add(label);
                    }
                    imagePanel.revalidate();
                    imagePanel.repaint();
                    startSlideshow();
                } 
                catch(Exception e) 
                {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error loading images.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    private void startSlideshow() 
    {
        if (imagePanel.getComponentCount() > 0) {
            slideshowTimer = new Timer(3000, e -> cardLayout.next(imagePanel));
            slideshowTimer.start();
        }
    }

    private void stopSlideshow() 
    {
        if (slideshowTimer != null && slideshowTimer.isRunning()) {
            slideshowTimer.stop();
        }
    }

    public static void main(String[] args) 
    {
        SwingUtilities.invokeLater(() -> new Destinations().setVisible(true));
    }
}