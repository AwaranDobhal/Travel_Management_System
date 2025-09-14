package travel.management.system;
import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class ViewHotels extends JFrame 
{

    private final String[] imagePaths = {
        "images/hotel1.jpeg", "images/hotel2.jpeg", "images/hotel3.jpg",
        "images/hotel4.jpeg", "images/hotel5.jpeg", "images/hotel6.jpg",
        "images/hotel7.jpeg", "images/hotel8.jpeg", "images/hotel9.jpeg",
        "images/hotel10.jpg"
    };

    private JPanel imagePanel;
    private CardLayout cardLayout;
    private Timer slideshowTimer;
    private String username;

    public ViewHotels(String username) 
    {
        this.username = username;
        setTitle("Travel Management System - View Hotels");
        setSize(1920, 1080);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setLayout(null);

        JPanel contentPane = new JPanel(new BorderLayout());
        contentPane.setBackground(new Color(240, 240, 240));
        setContentPane(contentPane);

        JPanel header = new JPanel(new BorderLayout());
        header.setPreferredSize(new Dimension(1920, 100));
        header.setBackground(new Color(25, 25, 112));
        header.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 50));
        contentPane.add(header, BorderLayout.NORTH);

        JLabel lblTitle = new JLabel("Explore Our Exclusive Hotels");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 46));
        header.add(lblTitle, BorderLayout.WEST);

        JLabel lblWelcome = new JLabel("Welcome, " + username);
        lblWelcome.setForeground(new Color(255, 215, 0));
        lblWelcome.setFont(new Font("Arial", Font.ITALIC, 24));
        lblWelcome.setHorizontalAlignment(SwingConstants.RIGHT);
        header.add(lblWelcome, BorderLayout.EAST);

        cardLayout = new CardLayout();
        imagePanel = new JPanel(cardLayout);
        imagePanel.setBackground(new Color(220, 220, 220));
        imagePanel.setBorder(BorderFactory.createLineBorder(new Color(105, 105, 105), 2, true));
        contentPane.add(imagePanel, BorderLayout.CENTER);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        footer.setPreferredSize(new Dimension(1920, 80));
        footer.setBackground(new Color(140, 140, 240));
        contentPane.add(footer, BorderLayout.SOUTH);

        JButton btnBack = new JButton("Back to Dashboard");
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 24));
        btnBack.setBackground(new Color(220, 120, 60));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusPainted(false);
        btnBack.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(150, 10, 40), 2),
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
            protected List<JLabel> doInBackground() 
            {
                List<JLabel> labels = new ArrayList<>();
                for (String path : imagePaths) {
                    URL imageUrl = ClassLoader.getSystemResource(path);
                    JLabel label;
                    if(imageUrl != null) {
                        ImageIcon icon = new ImageIcon(imageUrl);
                        Image scaled = icon.getImage().getScaledInstance(1620, 700, Image.SCALE_SMOOTH);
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
                        JPanel wrapper = new JPanel(new GridBagLayout());
                        wrapper.setBackground(new Color(220, 220, 220));
                        wrapper.add(label);
                        imagePanel.add(wrapper);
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
        if(imagePanel.getComponentCount() > 0) {
            slideshowTimer = new Timer(3000, e -> cardLayout.next(imagePanel));
            slideshowTimer.start();
        }
    }

    private void stopSlideshow() 
    {
        if(slideshowTimer != null && slideshowTimer.isRunning()) {
            slideshowTimer.stop();
        }
    }

    public static void main(String[] args) 
    {
        SwingUtilities.invokeLater(() -> new ViewHotels("AwaranDobhal").setVisible(true));
    }
}