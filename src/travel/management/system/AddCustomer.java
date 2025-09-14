package travel.management.system;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class AddCustomer extends JFrame 
{
    private JPanel contentPane;
    private JTextField tUsername, tNumber, tName, tCountry, tAddress, tPhone, tEmail;
    private JComboBox<String> comboId;
    private JRadioButton rMale, rFemale;
    private ButtonGroup genderGroup;
    private String username;

    public AddCustomer(String username)
    {
        this.username = username;
        setTitle("Travel Management System - Add New Customer");
        setSize(1920,1080);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        
        contentPane = new JPanel();
        contentPane.setLayout(null);
        contentPane.setBackground(new Color(245, 250, 255));
        setContentPane(contentPane);

        JPanel header = new JPanel();
        header.setBounds(0, 0, 1920, 80);
        header.setBackground(new Color(0, 128, 128));
        header.setLayout(null);
        contentPane.add(header);

        JLabel lblTitle = new JLabel("Add New Customer");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 36));
        lblTitle.setBounds(50, 20, 500, 40);
        header.add(lblTitle);

        Font labelFont = new Font("Segoe UI", Font.PLAIN, 24);
        
        JLabel lblUsername = new JLabel("Username :");
        lblUsername.setFont(labelFont);
        lblUsername.setBounds(150, 120, 200, 30);
        contentPane.add(lblUsername);

        tUsername = new JTextField();
        tUsername.setBounds(450, 120, 350, 30);
        contentPane.add(tUsername);

        JLabel lblIdType = new JLabel("ID Type :");
        lblIdType.setFont(labelFont);
        lblIdType.setBounds(150, 180, 200, 30);
        contentPane.add(lblIdType);

        comboId = new JComboBox<>(new String[] { "Passport", "Aadhar Card", "Voter ID", "Driving License" });
        comboId.setBounds(450, 180, 350, 30);
        contentPane.add(comboId);

        JLabel lblIdNumber = new JLabel("ID Number :");
        lblIdNumber.setFont(labelFont);
        lblIdNumber.setBounds(150, 240, 200, 30);
        contentPane.add(lblIdNumber);

        tNumber = new JTextField();
        tNumber.setBounds(450, 240, 350, 30);
        contentPane.add(tNumber);

        JLabel lblName = new JLabel("Name :");
        lblName.setFont(labelFont);
        lblName.setBounds(150, 300, 200, 30);
        contentPane.add(lblName);

        tName = new JTextField();
        tName.setBounds(450, 300, 350, 30);
        contentPane.add(tName);

        JLabel lblGender = new JLabel("Gender :");
        lblGender.setFont(labelFont);
        lblGender.setBounds(150, 360, 200, 30);
        contentPane.add(lblGender);

        rMale = new JRadioButton("Male");
        rFemale = new JRadioButton("Female");
        rMale.setFont(labelFont);
        rFemale.setFont(labelFont);
        rMale.setBackground(contentPane.getBackground());
        rFemale.setBackground(contentPane.getBackground());
        rMale.setBounds(450, 360, 120, 30);
        rFemale.setBounds(590, 360, 120, 30);
        genderGroup = new ButtonGroup();
        genderGroup.add(rMale);
        genderGroup.add(rFemale);
        contentPane.add(rMale);
        contentPane.add(rFemale);
        
        JLabel lblCountry = new JLabel("Country :");
        lblCountry.setFont(labelFont);
        lblCountry.setBounds(150, 420, 200, 30);
        contentPane.add(lblCountry);

        tCountry = new JTextField();
        tCountry.setBounds(450, 420, 350, 30);
        contentPane.add(tCountry);

        JLabel lblAddress = new JLabel("Address :");
        lblAddress.setFont(labelFont);
        lblAddress.setBounds(150, 480, 200, 30);
        contentPane.add(lblAddress);

        tAddress = new JTextField();
        tAddress.setBounds(450, 480, 350, 30);
        contentPane.add(tAddress);

        JLabel lblPhone = new JLabel("Phone :");
        lblPhone.setFont(labelFont);
        lblPhone.setBounds(150, 540, 200, 30);
        contentPane.add(lblPhone);

        tPhone = new JTextField();
        tPhone.setBounds(450, 540, 350, 30);
        contentPane.add(tPhone);

        JLabel lblEmail = new JLabel("Email :");
        lblEmail.setFont(labelFont);
        lblEmail.setBounds(150, 600, 200, 30);
        contentPane.add(lblEmail);

        tEmail = new JTextField();
        tEmail.setBounds(450, 600, 350, 30);
        contentPane.add(tEmail);
        
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("images/newcustomer.png"));
        Image scaledImage = icon.getImage().getScaledInstance(500, 700, Image.SCALE_SMOOTH);
        ImageIcon finalIcon = new ImageIcon(scaledImage);

        JLabel imageLabel = new JLabel(finalIcon);
        imageLabel.setBounds(1000, 90, 500, 700);
        contentPane.add(imageLabel);
        
        JButton btnAdd = new JButton("Add Customer");
        btnAdd.setBounds(450, 680, 200, 50);
        btnAdd.setBackground(new Color(0, 128, 128));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(new Font("Segoe UI", Font.BOLD, 24));
        contentPane.add(btnAdd);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(670, 680, 150, 50);
        btnBack.setBackground(Color.GRAY);
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 24));
        contentPane.add(btnBack);
        
        try 
        {
            Database_Connection connect = new Database_Connection();
            String query = "SELECT * FROM account WHERE username = ?";
            PreparedStatement ps = connect.connection.prepareStatement(query);
            ps.setString(1, this.username);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) 
            {
                tUsername.setText(rs.getString("username"));
                tName.setText(rs.getString("name"));
            }
        } 
        catch(SQLException e) 
        {
            System.out.println("Error fetching user data: " + e.getMessage());
        }
        
        btnAdd.addActionListener(e -> {
            String gender = rMale.isSelected() ? "Male" : rFemale.isSelected() ? "Female" : "";
            try 
            {
                String s1 = tUsername.getText();
                String s2 = (String) comboId.getSelectedItem();
                String s3 = tNumber.getText();
                String s4 = tName.getText();
                String s5 = gender;
                String s6 = tCountry.getText();
                String s7 = tAddress.getText();
                String s8 = tPhone.getText();
                String s9 = tEmail.getText();

                if(s1.isEmpty() || s3.isEmpty() || s4.isEmpty() || s5.isEmpty() || s6.isEmpty() || s7.isEmpty() || s8.isEmpty() || s9.isEmpty()) 
                {
                    JOptionPane.showMessageDialog(null, "Please fill all fields.");
                    return;
                }

                String query = "INSERT INTO customer (username, id, number, name, gender, country, address, phone, email) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)";
                Database_Connection connect = new Database_Connection();
                PreparedStatement ps = connect.connection.prepareStatement(query);
                ps.setString(1, s1);
                ps.setString(2, s2);
                ps.setString(3, s3);
                ps.setString(4, s4);
                ps.setString(5, s5);
                ps.setString(6, s6);
                ps.setString(7, s7);
                ps.setString(8, s8);
                ps.setString(9, s9);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(null, "Customer Added Successfully");
                setVisible(false);
            } 
            catch(SQLException ex) 
            {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        });

        btnBack.addActionListener(e -> {
            setVisible(false);
        });
    }

    public static void main(String[] args) 
    {
        new AddCustomer("AwaranDobhal").setVisible(true);
    }
}