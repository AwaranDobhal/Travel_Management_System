package travel.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookPackage extends JFrame implements ActionListener 
{
    JTextField tfpersons, tfNumber, tfPhone;
    JTextField labelUsername;
    JLabel labelPrice;
    JComboBox<String> cPackage, cId;
    JButton b1, b2, checkPriceButton;
    String username;

    public BookPackage(String username) 
    {
        this.username = username;
        setTitle("Travel Management System - Book Package");
        setSize(1920, 1080);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setLayout(null);

        JPanel header = new JPanel();
        header.setBounds(0, 0, 1920, 80);
        header.setBackground(new Color(0, 128, 128));
        header.setLayout(null);
        add(header);

        JLabel lblTitle = new JLabel("Book Package");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 36));
        lblTitle.setBounds(50, 20, 500, 40);
        header.add(lblTitle);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("images/bookpackage.jpeg"));
        Image i2 = i1.getImage().getScaledInstance(2000, 700, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(i2));
        imageLabel.setBounds(0, 77, 1920, 710);
        add(imageLabel);

        JPanel formPanel = new JPanel();
        formPanel.setBounds(0, 0, 600, 800);
        formPanel.setBackground(new Color(0, 0, 0, 180));
        formPanel.setLayout(new GridBagLayout());
        imageLabel.add(formPanel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblUsername.setForeground(new Color(0, 255, 0));
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(lblUsername, gbc);

        labelUsername = new JTextField();
        labelUsername.setFont(new Font("Tahoma", Font.PLAIN, 18));
        gbc.gridx = 1;
        gbc.gridy = 0;
        formPanel.add(labelUsername, gbc);

        JLabel lblPackage = new JLabel("Select Package:");
        lblPackage.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblPackage.setForeground(new Color(0, 255, 0));
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(lblPackage, gbc);

        String[] packageNames = {"BRONZE PACKAGE", "SILVER PACKAGE", "GOLD PACKAGE"};
        cPackage = new JComboBox<>(packageNames);
        cPackage.setFont(new Font("Tahoma", Font.PLAIN, 18));
        gbc.gridx = 1;
        gbc.gridy = 1;
        formPanel.add(cPackage, gbc);

        JLabel lblPersons = new JLabel("Total Persons:");
        lblPersons.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblPersons.setForeground(new Color(0, 255, 0));
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(lblPersons, gbc);

        tfpersons = new JTextField("1");
        tfpersons.setFont(new Font("Tahoma", Font.PLAIN, 18));
        gbc.gridx = 1;
        gbc.gridy = 2;
        formPanel.add(tfpersons, gbc);

        JLabel lblId = new JLabel("ID:");
        lblId.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblId.setForeground(new Color(0, 255, 0));
        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(lblId, gbc);

        String[] idTypes = {"Passport", "Aadhar Card", "Voter ID", "Driving License"};
        cId = new JComboBox<>(idTypes);
        cId.setFont(new Font("Tahoma", Font.PLAIN, 18));
        gbc.gridx = 1;
        gbc.gridy = 3;
        formPanel.add(cId, gbc);

        JLabel lblNumber = new JLabel("ID Number:");
        lblNumber.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblNumber.setForeground(new Color(0, 255, 0));
        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(lblNumber, gbc);

        tfNumber = new JTextField();
        tfNumber.setFont(new Font("Tahoma", Font.PLAIN, 18));
        gbc.gridx = 1;
        gbc.gridy = 4;
        formPanel.add(tfNumber, gbc);

        JLabel lblPhone = new JLabel("Phone:");
        lblPhone.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblPhone.setForeground(new Color(0, 255, 0));
        gbc.gridx = 0;
        gbc.gridy = 5;
        formPanel.add(lblPhone, gbc);

        tfPhone = new JTextField();
        tfPhone.setFont(new Font("Tahoma", Font.PLAIN, 18));
        gbc.gridx = 1;
        gbc.gridy = 5;
        formPanel.add(tfPhone, gbc);

        JLabel lblPrice = new JLabel("Total Price:");
        lblPrice.setFont(new Font("Tahoma", Font.BOLD, 22));
        lblPrice.setForeground(Color.RED);
        gbc.gridx = 0;
        gbc.gridy = 6;
        formPanel.add(lblPrice, gbc);

        labelPrice = new JLabel("Rs. 0");
        labelPrice.setFont(new Font("Tahoma", Font.BOLD, 22));
        labelPrice.setForeground(Color.RED);
        gbc.gridx = 1;
        gbc.gridy = 6;
        formPanel.add(labelPrice, gbc);

        checkPriceButton = new JButton("Check Price");
        checkPriceButton.setBackground(new Color(0, 128, 128));
        checkPriceButton.setForeground(Color.WHITE);
        checkPriceButton.setFont(new Font("Tahoma", Font.BOLD, 18));
        checkPriceButton.addActionListener(this);
        gbc.gridx = 0;
        gbc.gridy = 7;
        formPanel.add(checkPriceButton, gbc);
        
        b1 = new JButton("Book Package");
        b1.setBackground(new Color(0, 128, 128));
        b1.setForeground(Color.WHITE);
        b1.setFont(new Font("Tahoma", Font.BOLD, 18));
        b1.addActionListener(this);
        gbc.gridx = 0;
        gbc.gridy = 8;
        formPanel.add(b1, gbc);

        b2 = new JButton("Back");
        b2.setBackground(new Color(0, 128, 128));
        b2.setForeground(Color.WHITE);
        b2.setFont(new Font("Tahoma", Font.BOLD, 18));
        b2.addActionListener(e -> {
        	setVisible(false);
        });
        
        gbc.gridx = 1;
        gbc.gridy = 8;
        formPanel.add(b2, gbc);

        try 
        {
            Database_Connection connect = new Database_Connection();
            String query = "SELECT * FROM customer WHERE username = ?";
            PreparedStatement ps = connect.connection.prepareStatement(query);
            ps.setString(1, this.username);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) 
            {
                labelUsername.setText(rs.getString("username"));
                cId.setSelectedItem(rs.getString("id"));
                tfNumber.setText(rs.getString("number"));
                tfPhone.setText(rs.getString("phone"));
            }

        } 
        catch(SQLException e) 
        {
            e.printStackTrace();
        }

        updatePrice();

        setVisible(true);
    }

    private void updatePrice() 
    {
        String selectedPackage = (String) cPackage.getSelectedItem();
        int price = 0;
        int persons = 0;
        try 
        {
            persons = Integer.parseInt(tfpersons.getText());
            if(persons <= 0) 
            {
                 JOptionPane.showMessageDialog(this, "Number of persons must be greater than 0.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                 tfpersons.setText("1");
                 return;
            }
        } 
        catch(NumberFormatException e) 
        {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for persons.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            tfpersons.setText("1");
            return;
        }

        switch(selectedPackage) 
        {
            case "BRONZE PACKAGE":
                price = 12000;
                break;
            case "SILVER PACKAGE":
                price = 25000;
                break;
            case "GOLD PACKAGE":
                price = 50000;
                break;
        }

        labelPrice.setText("Rs. " + (price * persons));
    }

    @Override
    public void actionPerformed(ActionEvent ae) 
    {
        if(ae.getSource() == b1) 
        {
            String selectedPackage = (String) cPackage.getSelectedItem();
            String persons = tfpersons.getText();
            String id = (String) cId.getSelectedItem();
            String number = tfNumber.getText();
            String phone = tfPhone.getText();
            String price = labelPrice.getText().replace("Rs. ", "");

            if(persons.isEmpty() || id == null || number.isEmpty() || phone.isEmpty()) 
            {
                JOptionPane.showMessageDialog(this, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try 
            {
                Database_Connection connect = new Database_Connection();
                String query = "INSERT INTO bookpackage (username, package_name, total_persons, id_type, id_number, phone, total_price) VALUES(?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement ps = connect.connection.prepareStatement(query);
                ps.setString(1, this.username);
                ps.setString(2, selectedPackage);
                ps.setString(3, persons);
                ps.setString(4, id);
                ps.setString(5, number);
                ps.setString(6, phone);
                ps.setString(7, price);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Package Booked Successfully!");
                setVisible(false);
            } 
            catch (SQLException e) 
            {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "An error occurred while booking. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } 
        else if(ae.getSource() == b2) 
        {
            setVisible(false);
        } 
        else if(ae.getSource() == checkPriceButton) 
        {
            updatePrice();
        }
    }

    public static void main(String[] args) 
    {
        SwingUtilities.invokeLater(() -> new BookPackage("AwaranDobhal"));
    }
}