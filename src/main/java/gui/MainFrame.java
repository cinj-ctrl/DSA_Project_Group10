/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package gui;

import gui.PropertiesPanel;
import gui.ReportsPanel;
import gui.ClientPanel;
import gui.TransactionPanel;
import gui.GUITheme;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 *
 * @author Cindrake Josh
 */
public class MainFrame extends JFrame implements ActionListener{

    private JButton btnProperties, btnTransaction, btnClient, btnReports, btnLogout;
    
    private JLabel hdrRealEstatePro;
    private JPanel pnlHeader;
    private JPanel defPanel;
    
    private PropertiesPanel propertiesPNL;
    private ReportsPanel reportPNL;
    private ClientPanel clientPNL;
    
    PropertiesPanel properties = new PropertiesPanel();
    TransactionPanel transactionPanel = new TransactionPanel();
    ReportsPanel rcontrols = new ReportsPanel();
    ClientPanel client = new ClientPanel();
    
            
    public MainFrame() {
        setTitle("Real Estate Management System");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(GUITheme.BG_CANVAS);
               
        pnlHeader = new JPanel();
        pnlHeader.setLayout(null);
        pnlHeader.setBounds(0, 0, 1000, 70);
        add(pnlHeader);
           
        hdrRealEstatePro = new JLabel("RealEstate Pro");
        hdrRealEstatePro.setBounds(10, 15, 200, 50);
        pnlHeader.add(hdrRealEstatePro);
        
        pnlHeader.setBackground(GUITheme.NAVY_PRIMARY);
        hdrRealEstatePro.setForeground(Color.WHITE);
        hdrRealEstatePro.setFont(GUITheme.FONT_BRAND);
        hdrRealEstatePro.setBounds(20, 10, 260, 50);
        
        btnProperties = new JButton("Properties");
        btnProperties.setBounds(440, 15, 100, 40);
        pnlHeader.add(btnProperties);

        btnTransaction = new JButton("Transactions");
        btnTransaction.setBounds(548, 15, 118, 40);
        pnlHeader.add(btnTransaction);

        btnClient = new JButton("Clients");
        btnClient.setBounds(674, 15, 92, 40);
        pnlHeader.add(btnClient);

        btnReports = new JButton("Reports");
        btnReports.setBounds(774, 15, 96, 40);
        pnlHeader.add(btnReports);

        btnLogout = new JButton("Logout");
        btnLogout.setBounds(878, 15, 102, 40);
        pnlHeader.add(btnLogout);
              
        properties.setBounds(0, 70, 1000, 530);
        transactionPanel.setBounds(0, 70, 1000, 530);
        rcontrols.setBounds(0, 70, 1000, 530);
        client.setBounds(0, 70, 1000, 530);
        
        styleNavButton(btnProperties, true);
        styleNavButton(btnTransaction, false);
        styleNavButton(btnClient, false);
        styleNavButton(btnReports, false);
        styleNavButton(btnLogout, false);
        
        btnProperties.addActionListener(this);
        btnTransaction.addActionListener(this);
        btnClient.addActionListener(this);
        btnReports.addActionListener(this);           

        transactionPanel.setPropertiesGUI(properties);
        transactionPanel.setReportControls(rcontrols);
        transactionPanel.setClientGUI(client);
        btnLogout.addActionListener(this);
        
        defPanel = properties;
        add(defPanel);
    }
    
    
    
    public void setPropertiesGUI(PropertiesPanel propertiesPNL) {
    this.propertiesPNL = propertiesPNL;
    }

    public void setReportControls(ReportsPanel reportPNL) {
    this.reportPNL = reportPNL;
    }
    
    public void setclientgui(ClientPanel clientPNL) {
    this.clientPNL = clientPNL;
    }
    

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnLogout) {
            logout();
            return;
        }

        remove(defPanel);
        
        if (e.getSource() == btnProperties) {
            defPanel = properties;
            properties.loadDataTable();
            rcontrols.loadReportData();
            styleNavButton(btnProperties, true);
            styleNavButton(btnTransaction, false);
            styleNavButton(btnClient, false);
            styleNavButton(btnReports, false);
      } else if (e.getSource() == btnTransaction) {
            defPanel = transactionPanel;
            transactionPanel.loadDataTable();
            rcontrols.loadReportData();
            styleNavButton(btnTransaction, true);
            styleNavButton(btnProperties, false);
            styleNavButton(btnClient, false);
            styleNavButton(btnReports, false);
      } else if (e.getSource() == btnClient) {
            defPanel = client;
            client.loadClients();
            rcontrols.loadReportData();
            styleNavButton(btnClient, true);
            styleNavButton(btnTransaction, false);
            styleNavButton(btnProperties, false);
            styleNavButton(btnReports, false);
      } else if (e.getSource() == btnReports) {
            defPanel = rcontrols;
            rcontrols.loadReportData();
            styleNavButton(btnReports, true);
            styleNavButton(btnTransaction, false);
            styleNavButton(btnClient, false);
            styleNavButton(btnProperties, false);
    
    }
        
        add(defPanel); 
        revalidate();      
        repaint();
        
        
    }
    
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to log out?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            SwingUtilities.invokeLater(() -> {
                LoginFrame loginFrame = new LoginFrame();
                loginFrame.setLocationRelativeTo(null);
                loginFrame.setVisible(true);
            });
            dispose();
        }
    }
    
    private void styleNavButton(JButton btn, boolean active) {
        GUITheme.styleButton(btn, active ? GUITheme.ACCENT_BLUE : GUITheme.NAVY_ACTIVE);
    }
}
