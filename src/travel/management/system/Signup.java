package travel.management.system;
import java.awt.Color; 
import java.awt.Font; 
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon; 
import javax.swing.JButton; 
import javax.swing.JFrame; 
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel; 
import javax.swing.JTextField; 
import javax.swing.JPasswordField; 
import javax.swing.border.LineBorder;

public class Signup extends JFrame implements ActionListener
{
	JButton create;
	JTextField tfusername,tfname,tfemail,tfpassword;
    public Signup() 
    {
        setSize(1920, 1080);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setTitle("Travel Management System - Signup");
        setLayout(null);

        ImageIcon bgIcon = new ImageIcon(ClassLoader.getSystemResource("images/signupbg.jpeg"));
        Image bgImage = bgIcon.getImage().getScaledInstance(1920, 1080, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(bgImage));
        background.setBounds(0, 0, 1920, 1080);
        setContentPane(background);
        background.setLayout(null);

        JPanel container = new JPanel();
        container.setLayout(null);
        container.setBounds(335, 150, 850, 500);
        background.add(container);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(58, 123, 213));
        panel.setBounds(0, 0, 400, 500);
        panel.setLayout(null);
        container.add(panel);

        ImageIcon icon1 = new ImageIcon(ClassLoader.getSystemResource("images/signup.PNG"));
        Image icon = icon1.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        JLabel image = new JLabel(new ImageIcon(icon));
        image.setBounds(100, 150, 200, 200);
        panel.add(image);
        
        JPanel panel2 = new JPanel();
        panel2.setLayout(null);
        panel2.setBounds(400, 0, 450, 500);
        panel2.setBackground(new Color(245, 245, 245));
        panel2.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        container.add(panel2);

        JLabel lbname = new JLabel("Full Name");
        lbname.setBounds(60, 30, 150, 25);
        lbname.setFont(new Font("SansSerif", Font.BOLD, 20));
        lbname.setForeground(new Color(33, 37, 41));
        panel2.add(lbname);

        tfname = new JTextField();
        tfname.setBounds(60, 65, 330, 35);
        tfname.setFont(new Font("SansSerif", Font.PLAIN, 16));
        tfname.setBorder(BorderFactory.createLineBorder(new Color(58, 123, 213), 2));
        panel2.add(tfname);

        JLabel lbusername = new JLabel("Username");
        lbusername.setBounds(60, 115, 150, 25);
        lbusername.setFont(new Font("SansSerif", Font.BOLD, 20));
        lbusername.setForeground(new Color(33, 37, 41));
        panel2.add(lbusername);

        tfusername = new JTextField();
        tfusername.setBounds(60, 150, 330, 35);
        tfusername.setFont(new Font("SansSerif", Font.PLAIN, 16));
        tfusername.setBorder(BorderFactory.createLineBorder(new Color(58, 123, 213), 2));
        panel2.add(tfusername);

        JLabel lbpassword = new JLabel("Password");
        lbpassword.setBounds(60, 200, 150, 25);
        lbpassword.setFont(new Font("SansSerif", Font.BOLD, 20));
        lbpassword.setForeground(new Color(33, 37, 41));
        panel2.add(lbpassword);

        tfpassword = new JPasswordField();
        tfpassword.setBounds(60, 235, 330, 35);
        tfpassword.setFont(new Font("SansSerif", Font.PLAIN, 16));
        tfpassword.setBorder(BorderFactory.createLineBorder(new Color(58, 123, 213), 2));
        panel2.add(tfpassword);
        
        JLabel lbemail = new JLabel("Email");
        lbemail.setBounds(60, 285, 150, 25);
        lbemail.setFont(new Font("SansSerif", Font.BOLD, 20));
        lbemail.setForeground(new Color(33, 37, 41));
        panel2.add(lbemail);

        tfemail = new JTextField();
        tfemail.setBounds(60, 320, 330, 35);
        tfemail.setFont(new Font("SansSerif", Font.PLAIN, 16));
        tfemail.setBorder(BorderFactory.createLineBorder(new Color(58, 123, 213), 2));
        panel2.add(tfemail);

        create = new JButton("Create Account");
        create.setBounds(60, 390, 330, 40);
        create.setBackground(new Color(40, 180, 99));
        create.setForeground(Color.WHITE);
        create.setFont(new Font("SansSerif", Font.BOLD, 16));
        create.setBorder(new LineBorder(new Color(30, 140, 70), 2));
        create.setFocusPainted(false);
        create.addActionListener(this);
        panel2.add(create);

        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent action)
    {
    	if(action.getSource() == create)
    	{
    		String username = tfusername.getText();
    		String name = tfname.getText();
    		String password = tfpassword.getText();
    		String email = tfemail.getText();
    		
    		String query = "INSERT INTO account (username, name, password, email) VALUES (?, ?, ?, ?)";
    		try 
    		{
    			Database_Connection obj = new Database_Connection();
                PreparedStatement ps = obj.connection.prepareStatement(query);
                ps.setString(1, username);
                ps.setString(2, name);
                ps.setString(3, password);
                ps.setString(4, email);
                ps.executeUpdate();
    			
    			JOptionPane.showMessageDialog(null, "Account Created Successfully");
    			
    			setVisible(false);
    			
    			new Login();
			} 
    		catch(Exception e) 
    		{
				e.printStackTrace();
			}
    	}
    	else
    	{
    		JOptionPane.showMessageDialog(null, "Account Creation Unsuccessful");
    	}
    }
    

    public static void main(String[] args) 
    {
        new Signup();
    }
}