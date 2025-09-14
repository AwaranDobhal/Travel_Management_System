package travel.management.system;
import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewCustomer extends JFrame 
{
    private JTable table;
    private JButton btnBack;
    private JLabel bgImageLabel;

    public ViewCustomer(String username) 
    {
        setTitle("Travel Management System - Customer Details");
        setSize(1920, 1080);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setLayout(null);

        JPanel contentPaneWithBackground = new JPanel(null);
        contentPaneWithBackground.setBackground(new Color(245, 250, 255));
        
        bgImageLabel = new JLabel();
        ImageIcon bgImageIcon = new ImageIcon(ClassLoader.getSystemResource("images/viewall.jpeg"));
        Image bgScaledImage = bgImageIcon.getImage().getScaledInstance(1580, 500, Image.SCALE_SMOOTH);
        bgImageLabel.setIcon(new ImageIcon(bgScaledImage));
        bgImageLabel.setBounds(0, 495, 1920, 500);
        contentPaneWithBackground.add(bgImageLabel);
        
        setContentPane(contentPaneWithBackground);

        JPanel header = new JPanel();
        header.setBounds(0, 0, 1920, 100);
        header.setBackground(new Color(0, 128, 128));
        header.setLayout(null);
        contentPaneWithBackground.add(header);

        JLabel lblTitle = new JLabel("Customer Details");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 48));
        lblTitle.setBounds(50, 20, 500, 50);
        header.add(lblTitle);
        
        table = new JTable();
        table.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        table.setRowHeight(35);
        table.setEnabled(false);

        DefaultTableModel tableModel = new DefaultTableModel();
        table.setModel(tableModel);
          
        tableModel.addColumn("Field");
        tableModel.addColumn("Value");

        try 
        {
            Database_Connection connect = new Database_Connection();
            String query = "SELECT * FROM customer WHERE username = ?";
            PreparedStatement ps = connect.connection.prepareStatement(query);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if(rs.next()) 
            {
                tableModel.addRow(new Object[]{"Username", rs.getString("username")});
                tableModel.addRow(new Object[]{"ID Type", rs.getString("id")});
                tableModel.addRow(new Object[]{"ID Number", rs.getString("number")});
                tableModel.addRow(new Object[]{"Name", rs.getString("name")});
                tableModel.addRow(new Object[]{"Gender", rs.getString("gender")});
                tableModel.addRow(new Object[]{"Country", rs.getString("country")});
                tableModel.addRow(new Object[]{"Address", rs.getString("address")});
                tableModel.addRow(new Object[]{"Phone", rs.getString("phone")});
                tableModel.addRow(new Object[]{"Email", rs.getString("email")});
            } 
            else 
            {
                JOptionPane.showMessageDialog(this, "No customer found with that username.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } 
        catch(Exception e) 
        {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }

        int rowCount = table.getRowCount();
        int tablePreferredHeight = rowCount * table.getRowHeight();
        if(table.getTableHeader() != null) 
        {
            tablePreferredHeight += table.getTableHeader().getPreferredSize().height;
        }

        JScrollPane scrollPane = new JScrollPane(table);
        int actualTableHeight = Math.min(tablePreferredHeight, 500);
          
        scrollPane.setBounds(375, 110, 800, actualTableHeight);
        contentPaneWithBackground.add(scrollPane);

        table.getColumnModel().getColumn(0).setPreferredWidth(200);
        table.getColumnModel().getColumn(1).setPreferredWidth(600);
          
        btnBack = new JButton("Back");
        btnBack.setBounds(700, 450, 120, 35);
        btnBack.setBackground(Color.GRAY);
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 24));
        
        btnBack.addActionListener(e -> {
        	setVisible(false);
        });
        contentPaneWithBackground.add(btnBack);
    }

    public static void main(String[] args) 
    {
        EventQueue.invokeLater(() -> {
            try 
            {
                ViewCustomer frame = new ViewCustomer("AwaranDobhal");
                frame.setVisible(true);
            } 
            catch (Exception e) 
            {
                e.printStackTrace();
            }
        });
    }
}