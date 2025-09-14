package travel.management.system;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class UpdateCustomer extends JFrame 
{
    private JPanel contentPane;
    private JTextField tUsername, tNumber, tName, tCountry, tAddress, tPhone, tEmail;
    private JComboBox<String> comboId;
    private JRadioButton rMale, rFemale;
    private ButtonGroup genderGroup;
    private JButton btnUpdate, btnBack;

    public UpdateCustomer(String username) 
    {	
        setTitle("Travel Management System - Update Customer Details");
        setSize(1920, 1080);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setLayout(null);

        contentPane = new JPanel();
        contentPane.setLayout(null);
        contentPane.setBackground(new Color(245, 250, 255));
        setContentPane(contentPane);

        JPanel header = new JPanel();
        header.setBounds(0, 0, 1920, 80);
        header.setBackground(new Color(0, 128, 128));
        header.setLayout(null);
        contentPane.add(header);

        JLabel lblTitle = new JLabel("Update Customer Details");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 36));
        lblTitle.setBounds(50, 20, 600, 40);
        header.add(lblTitle);

        Font labelFont = new Font("Segoe UI", Font.PLAIN, 24);

        JLabel lblUsername = new JLabel("Username :");
        lblUsername.setFont(labelFont);
        lblUsername.setBounds(150, 120, 200, 30);
        contentPane.add(lblUsername);
        tUsername = new JTextField();
        tUsername.setBounds(450, 120, 350, 30);
        tUsername.setEditable(false);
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
        tName.setEditable(false);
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

        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("images/update.png"));
        Image scaledImage = icon.getImage().getScaledInstance(500, 700, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(scaledImage));
        imageLabel.setBounds(1000, 90, 500, 700);
        contentPane.add(imageLabel);

        btnUpdate = new JButton("Update Customer");
        btnUpdate.setBounds(450, 680, 250, 50);
        btnUpdate.setBackground(new Color(0, 128, 128));
        btnUpdate.setForeground(Color.WHITE);
        btnUpdate.setFont(new Font("Segoe UI", Font.BOLD, 24));
        contentPane.add(btnUpdate);

        btnBack = new JButton("Back");
        btnBack.setBounds(720, 680, 150, 50);
        btnBack.setBackground(Color.GRAY);
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 24));
        contentPane.add(btnBack);

        populateCustomerData(username);

        btnUpdate.addActionListener(e -> updateCustomerDetails(username));
        
        btnBack.addActionListener(e -> {
        	setVisible(false);
        });
    }

    private void populateCustomerData(String username) 
    {
        try 
        {
            Database_Connection connect = new Database_Connection();
            String query = "SELECT * FROM customer WHERE username = ?";
            PreparedStatement ps = connect.connection.prepareStatement(query);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) 
            {
                tUsername.setText(rs.getString("username"));
                comboId.setSelectedItem(rs.getString("id"));
                tNumber.setText(rs.getString("number"));
                tName.setText(rs.getString("name"));
                
                String gender = rs.getString("gender");
                if("Male".equals(gender)) 
                {
                    rMale.setSelected(true);
                } 
                else if("Female".equals(gender)) 
                {
                    rFemale.setSelected(true);
                }
                
                tCountry.setText(rs.getString("country"));
                tAddress.setText(rs.getString("address"));
                tPhone.setText(rs.getString("phone"));
                tEmail.setText(rs.getString("email"));
            } 
            else 
            {
                JOptionPane.showMessageDialog(this, "Customer not found.", "Error", JOptionPane.ERROR_MESSAGE);
                setVisible(false);
            }
        } 
        catch(Exception e) 
        {
            JOptionPane.showMessageDialog(this, "Error fetching data: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void updateCustomerDetails(String username) 
    {
        String idType = (String) comboId.getSelectedItem();
        String idNumber = tNumber.getText();
        String name = tName.getText();
        String gender = rMale.isSelected() ? "Male" : "Female";
        String country = tCountry.getText();
        String address = tAddress.getText();
        String phone = tPhone.getText();
        String email = tEmail.getText();

        try 
        {
            Database_Connection connect = new Database_Connection();
            String query = "UPDATE customer SET id = ?, number = ?, name = ?, gender = ?, country = ?, address = ?, phone = ?, email = ? WHERE username = ?";
            PreparedStatement ps = connect.connection.prepareStatement(query);
            ps.setString(1, idType);
            ps.setString(2, idNumber);
            ps.setString(3, name);
            ps.setString(4, gender);
            ps.setString(5, country);
            ps.setString(6, address);
            ps.setString(7, phone);
            ps.setString(8, email);
            ps.setString(9, username);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Customer details updated successfully!");
            setVisible(false);
        } 
        catch(Exception e) 
        {
            JOptionPane.showMessageDialog(this, "Error updating data: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    public static void main(String[] args) 
    {
        EventQueue.invokeLater(() -> {
            try 
            {
                UpdateCustomer frame = new UpdateCustomer("AwaranDobhal");
                frame.setVisible(true);
            } 
            catch (Exception e) 
            {
                e.printStackTrace();
            }
        });
    }
}