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

public class Login extends JFrame implements ActionListener 
{
    JTextField tfusername;
    JPasswordField tfpassword;
    JButton login, signup, password;

    public Login() 
    {
        setSize(1920, 1080);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setTitle("Travel Management System - Login");
        setLayout(null);

        ImageIcon bgIcon = new ImageIcon(ClassLoader.getSystemResource("images/loginbg.jpeg"));
        Image bgImage = bgIcon.getImage().getScaledInstance(1920, 1080, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(bgImage));
        background.setBounds(0, 0, 1920, 1080);
        setContentPane(background);
        background.setLayout(null);

        JPanel container = new JPanel();
        container.setLayout(null);
        container.setBounds(335, 210, 850, 400);
        background.add(container);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(58, 123, 213));
        panel.setBounds(0, 0, 400, 400);
        panel.setLayout(null);
        container.add(panel);

        ImageIcon icon1 = new ImageIcon(ClassLoader.getSystemResource("images/login.PNG"));
        Image icon = icon1.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        JLabel image = new JLabel(new ImageIcon(icon));
        image.setBounds(100, 100, 200, 200);
        panel.add(image);

        JPanel panel2 = new JPanel();
        panel2.setLayout(null);
        panel2.setBounds(400, 0, 450, 400);
        panel2.setBackground(new Color(245, 245, 245));
        panel2.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        container.add(panel2);

        JLabel lbusername = new JLabel("Username");
        lbusername.setBounds(60, 30, 150, 25);
        lbusername.setFont(new Font("SansSerif", Font.BOLD, 20));
        lbusername.setForeground(new Color(33, 37, 41));
        panel2.add(lbusername);

        tfusername = new JTextField();
        tfusername.setBounds(60, 65, 330, 35);
        tfusername.setFont(new Font("SansSerif", Font.PLAIN, 16));
        tfusername.setBorder(BorderFactory.createLineBorder(new Color(58, 123, 213), 2));
        panel2.add(tfusername);

        JLabel lbpassword = new JLabel("Password");
        lbpassword.setBounds(60, 115, 150, 25);
        lbpassword.setFont(new Font("SansSerif", Font.BOLD, 20));
        lbpassword.setForeground(new Color(33, 37, 41));
        panel2.add(lbpassword);

        tfpassword = new JPasswordField();
        tfpassword.setBounds(60, 150, 330, 35);
        tfpassword.setFont(new Font("SansSerif", Font.PLAIN, 16));
        tfpassword.setBorder(BorderFactory.createLineBorder(new Color(58, 123, 213), 2));
        panel2.add(tfpassword);

        login = new JButton("Login");
        login.setBounds(60, 210, 150, 35);
        login.setBackground(new Color(58, 123, 213));
        login.setForeground(Color.WHITE);
        login.setFont(new Font("SansSerif", Font.BOLD, 16));
        login.setBorder(new LineBorder(new Color(40, 90, 180), 2));
        login.setFocusPainted(false);
        login.addActionListener(this);
        panel2.add(login);

        signup = new JButton("Signup");
        signup.setBounds(240, 210, 150, 35);
        signup.setBackground(new Color(40, 180, 99));
        signup.setForeground(Color.WHITE);
        signup.setFont(new Font("SansSerif", Font.BOLD, 16));
        signup.setBorder(new LineBorder(new Color(30, 140, 70), 2));
        signup.setFocusPainted(false);
        signup.addActionListener(this);
        panel2.add(signup);

        password = new JButton("Forgot Password");
        password.setBounds(140, 270, 170, 35);
        password.setBackground(new Color(230, 126, 34));
        password.setForeground(Color.WHITE);
        password.setFont(new Font("SansSerif", Font.BOLD, 14));
        password.setBorder(new LineBorder(new Color(200, 100, 20), 2));
        password.setFocusPainted(false);
        password.addActionListener(this);
        panel2.add(password);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent action) 
    {
        if(action.getSource() == login) 
        {
            String username = tfusername.getText();
            String passwordText = new String(tfpassword.getPassword());
            String query = "select * from account where username = ? and password = ?";
            try 
            {
                Database_Connection obj = new Database_Connection();
                PreparedStatement ps = obj.connection.prepareStatement(query);
                ps.setString(1, username);
                ps.setString(2, passwordText);
                ResultSet result = ps.executeQuery();
                if(result.next()) 
                {
                    JOptionPane.showMessageDialog(null, "Login successful!");
                    setVisible(false);
                    new Loading(username);
                } 
                else 
                {
                    JOptionPane.showMessageDialog(null, "Invalid username or password.");
                }
            } 
            catch(Exception e) 
            {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error while logging in.");
            }
        } 
        else if(action.getSource() == signup) 
        {
            setVisible(false);
            new Signup();
        } 
        else 
        {
            setVisible(false);
            new ForgotPassword();
        }
    }

    public static void main(String[] args) 
    {
        new Login();
    }
}