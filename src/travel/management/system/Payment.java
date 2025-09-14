package travel.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Payment extends JFrame implements ActionListener 
{
    JTextField tfCardNumber, tfNameOnCard, tfExpiry, tfCVV, tfAmount;
    JButton btnPay, btnBack;

    public Payment(String username) 
    {
        setTitle("Travel Management System - Payment");
        setSize(1920, 1080);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setLayout(null);

        JPanel header = new JPanel();
        header.setBounds(0, 0, 1920, 80);
        header.setBackground(new Color(0, 128, 128));
        header.setLayout(null);
        add(header);

        JLabel lblTitle = new JLabel("Payment Portal");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 36));
        lblTitle.setBounds(50, 20, 500, 40);
        header.add(lblTitle);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("images/payment.jpeg"));
        Image i2 = i1.getImage().getScaledInstance(1920, 720, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(i2));
        imageLabel.setBounds(0, 77, 1920, 720);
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

        Dimension fieldSize = new Dimension(300, 35);

        JLabel lblCardNumber = new JLabel("Card Number:");
        lblCardNumber.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblCardNumber.setForeground(Color.GREEN);
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(lblCardNumber, gbc);

        tfCardNumber = new JTextField();
        tfCardNumber.setFont(new Font("Tahoma", Font.PLAIN, 18));
        tfCardNumber.setPreferredSize(fieldSize);
        gbc.gridx = 1;
        formPanel.add(tfCardNumber, gbc);
        
        JLabel lblName = new JLabel("Name on Card:");
        lblName.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblName.setForeground(Color.GREEN);
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(lblName, gbc);

        tfNameOnCard = new JTextField();
        tfNameOnCard.setFont(new Font("Tahoma", Font.PLAIN, 18));
        tfNameOnCard.setPreferredSize(fieldSize);
        gbc.gridx = 1;
        formPanel.add(tfNameOnCard, gbc);
        
        JLabel lblExpiry = new JLabel("Expiry (MM/YY):");
        lblExpiry.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblExpiry.setForeground(Color.GREEN);
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(lblExpiry, gbc);

        tfExpiry = new JTextField();
        tfExpiry.setFont(new Font("Tahoma", Font.PLAIN, 18));
        tfExpiry.setPreferredSize(new Dimension(150, 35));
        gbc.gridx = 1;
        formPanel.add(tfExpiry, gbc);

        JLabel lblCVV = new JLabel("CVV:");
        lblCVV.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblCVV.setForeground(Color.GREEN);
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(lblCVV, gbc);

        tfCVV = new JTextField();
        tfCVV.setFont(new Font("Tahoma", Font.PLAIN, 18));
        tfCVV.setPreferredSize(new Dimension(100, 35));
        gbc.gridx = 1;
        formPanel.add(tfCVV, gbc);

        JLabel lblAmount = new JLabel("Amount:");
        lblAmount.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblAmount.setForeground(Color.GREEN);
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(lblAmount, gbc);

        tfAmount = new JTextField();
        tfAmount.setFont(new Font("Tahoma", Font.PLAIN, 18));
        tfAmount.setPreferredSize(new Dimension(200, 35));
        gbc.gridx = 1;
        formPanel.add(tfAmount, gbc);

        btnPay = new JButton("Pay Now");
        btnPay.setBackground(new Color(0, 128, 128));
        btnPay.setForeground(Color.WHITE);
        btnPay.setFont(new Font("Tahoma", Font.BOLD, 18));
        btnPay.addActionListener(this);
        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(btnPay, gbc);

        btnBack = new JButton("Back");
        btnBack.setBackground(Color.GRAY);
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Tahoma", Font.BOLD, 18));
        btnBack.addActionListener(e -> setVisible(false));
        gbc.gridx = 1;
        formPanel.add(btnBack, gbc);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) 
    {
        if(ae.getSource() == btnPay) 
        {
            String card = tfCardNumber.getText();
            String name = tfNameOnCard.getText();
            String expiry = tfExpiry.getText();
            String cvv = tfCVV.getText();

            if(card.isEmpty() || name.isEmpty() || expiry.isEmpty() || cvv.isEmpty()) 
            {
                JOptionPane.showMessageDialog(this, "Please fill all payment details.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            JOptionPane.showMessageDialog(this, "Payment Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
            setVisible(false);
        }
    }

    public static void main(String[] args) 
    {
        SwingUtilities.invokeLater(() -> new Payment("AwaranDobhal"));
    }
}