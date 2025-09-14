package travel.management.system;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.border.LineBorder;
import javax.swing.JOptionPane;

public class ForgotPassword extends JFrame implements ActionListener 
{

    JTextField tfemail;
    JPasswordField tfnewpass;
    JButton reset;

    public ForgotPassword() 
    {
        setSize(1920, 1080);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setTitle("Travel Management System - Forgot Password");
        setLayout(null);

        ImageIcon bgIcon = new ImageIcon(ClassLoader.getSystemResource("images/forgotpasswordbg.jpg"));
        Image bgImage = bgIcon.getImage().getScaledInstance(1920, 1080, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(bgImage));
        background.setBounds(0, 0, 1920, 1080);
        setContentPane(background);
        background.setLayout(null);

        JPanel container = new JPanel();
        container.setLayout(null);
        container.setBounds(335, 240, 850, 350);
        background.add(container);

        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(58, 123, 213));
        leftPanel.setBounds(0, 0, 400, 350);
        leftPanel.setLayout(null);
        container.add(leftPanel);

        ImageIcon icon1 = new ImageIcon(ClassLoader.getSystemResource("images/forgotpassword.jpg"));
        Image icon = icon1.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        JLabel image = new JLabel(new ImageIcon(icon));
        image.setBounds(100, 75, 200, 200);
        leftPanel.add(image);

        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(null);
        rightPanel.setBounds(400, 0, 450, 350);
        rightPanel.setBackground(new Color(245, 245, 245));
        rightPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        container.add(rightPanel);

        JLabel lbemail = new JLabel("Registered Email");
        lbemail.setBounds(60, 30, 200, 25);
        lbemail.setFont(new Font("SansSerif", Font.BOLD, 20));
        lbemail.setForeground(new Color(33, 37, 41));
        rightPanel.add(lbemail);

        tfemail = new JTextField();
        tfemail.setBounds(60, 65, 330, 35);
        tfemail.setFont(new Font("SansSerif", Font.PLAIN, 16));
        tfemail.setBorder(BorderFactory.createLineBorder(new Color(58, 123, 213), 2));
        rightPanel.add(tfemail);

        JLabel lbnewpass = new JLabel("New Password");
        lbnewpass.setBounds(60, 115, 200, 25);
        lbnewpass.setFont(new Font("SansSerif", Font.BOLD, 20));
        lbnewpass.setForeground(new Color(33, 37, 41));
        rightPanel.add(lbnewpass);

        tfnewpass = new JPasswordField();
        tfnewpass.setBounds(60, 150, 330, 35);
        tfnewpass.setFont(new Font("SansSerif", Font.PLAIN, 16));
        tfnewpass.setBorder(BorderFactory.createLineBorder(new Color(58, 123, 213), 2));
        rightPanel.add(tfnewpass);

        reset = new JButton("Reset Password");
        reset.setBounds(140, 220, 170, 35);
        reset.setBackground(new Color(230, 126, 34));
        reset.setForeground(Color.WHITE);
        reset.setFont(new Font("SansSerif", Font.BOLD, 14));
        reset.setBorder(new LineBorder(new Color(200, 100, 20), 2));
        reset.setFocusPainted(false);
        reset.addActionListener(this);
        rightPanel.add(reset);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent action) 
    {
        if(action.getSource() == reset) 
        {
            String email = tfemail.getText();
            String newPassword = new String(tfnewpass.getPassword());
            String query = "SELECT * FROM account WHERE email = ?";
            try 
            {
                Database_Connection obj = new Database_Connection();
                PreparedStatement ps1 = obj.connection.prepareStatement(query);
                ps1.setString(1, email);
                ResultSet result = ps1.executeQuery();
                
                if(result.next()) 
                {
                    String updateQuery = "UPDATE account SET password = ? WHERE email = ?";
                    PreparedStatement ps2 = obj.connection.prepareStatement(updateQuery);
                    ps2.setString(1, newPassword);
                    ps2.setString(2, email);
                    ps2.executeUpdate();
                    
                    JOptionPane.showMessageDialog(null, "Password reset successfully!");
                    setVisible(false);
                    new Login();
                } 
                else 
                {
                    JOptionPane.showMessageDialog(null, "Email not found!");
                }
            } 
            catch(Exception e) 
            {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error occurred while resetting password.");
            }
        }
    }

    public static void main(String[] args) 
    {
        new ForgotPassword();
    }
}