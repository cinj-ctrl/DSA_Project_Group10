/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import database.DatabaseConnection;
import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginFrame extends JFrame implements ActionListener {
    private JPanel pnlHeader, pnlCard;
    private JLabel hdrBrand, titleLbl, userLbl, passLbl;
    private JTextField userField;
    private JPasswordField passField;
    private JButton loginButton;

    public LoginFrame() {
        setTitle("Real Estate Management - Admin Login");
        setSize(450, 340);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);
        getContentPane().setBackground(GUITheme.BG_CANVAS);

        // TOP HEADER BAR
        pnlHeader = new JPanel();
        pnlHeader.setLayout(null);
        pnlHeader.setBounds(0, 0, 450, 56);
        pnlHeader.setBackground(GUITheme.NAVY_PRIMARY);
        add(pnlHeader);

        hdrBrand = new JLabel("RealEstate Pro");
        hdrBrand.setBounds(18, 8, 250, 40);
        hdrBrand.setForeground(Color.WHITE);
        hdrBrand.setFont(GUITheme.FONT_BRAND);
        pnlHeader.add(hdrBrand);

        // LOGIN CARD
        pnlCard = new JPanel();
        pnlCard.setLayout(null);
        pnlCard.setBounds(25, 72, 380, 215);
        GUITheme.styleCardPanel(pnlCard);
        add(pnlCard);

        titleLbl = new JLabel("Admin Portal Login");
        titleLbl.setBounds(25, 16, 260, 28);
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 17));
        titleLbl.setForeground(GUITheme.NAVY_PRIMARY);
        pnlCard.add(titleLbl);

        userLbl = new JLabel("Username:");
        userLbl.setBounds(25, 62, 95, 25);
        userLbl.setFont(GUITheme.FONT_LABEL);
        userLbl.setForeground(GUITheme.TEXT_DARK);
        pnlCard.add(userLbl);

        userField = new JTextField();
        userField.setBounds(125, 62, 245, 30);
        userField.setFont(GUITheme.FONT_BODY);
        userField.setForeground(GUITheme.TEXT_DARK);
        pnlCard.add(userField);

        passLbl = new JLabel("Password:");
        passLbl.setBounds(25, 108, 95, 25);
        passLbl.setFont(GUITheme.FONT_LABEL);
        passLbl.setForeground(GUITheme.TEXT_DARK);
        pnlCard.add(passLbl);

        passField = new JPasswordField();
        passField.setBounds(125, 108, 245, 30);
        passField.setFont(GUITheme.FONT_BODY);
        passField.setForeground(GUITheme.TEXT_DARK);
        passField.addActionListener(this);
        pnlCard.add(passField);

        loginButton = new JButton("Login");
        loginButton.setBounds(125, 155, 245, 36);
        loginButton.addActionListener(this);
        GUITheme.styleButton(loginButton, GUITheme.NAVY_PRIMARY);
        pnlCard.add(loginButton);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String user = userField.getText().trim();
        String pass = new String(passField.getPassword()).trim();

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both username and password.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM users WHERE username=? AND password=?")) {
            pstmt.setString(1, user);
            pstmt.setString(2, pass);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                new MainFrame().setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials.", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}