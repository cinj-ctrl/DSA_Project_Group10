/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package gui;

import gui.propertiesGUI;
import gui.ReportControls;
import gui.ClientGUI;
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

    private JButton btnProperties;
    private JButton btnTransaction;
    private JButton btnClient;
    private JButton btnReports;
    
    private JLabel hdrRealEstatePro;
    private JPanel pnlHeader;
    private JPanel defPanel;
    
    private propertiesGUI propGui;
    private ReportControls reportControls;
    private ClientGUI clientgui;
    
    propertiesGUI properties = new propertiesGUI();
    TransactionPanel transactionPanel = new TransactionPanel();
    ReportControls rcontrols = new ReportControls();
    ClientGUI client = new ClientGUI();
    
            
    public MainFrame() {
        setTitle("Real Estate Management System");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(GUITheme.BG_CANVAS);
        
        //        GUI Theme
        
        
        pnlHeader = new JPanel();
        pnlHeader.setLayout(null);
        pnlHeader.setBackground(Color.gray);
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
        btnProperties.setBounds(500, 15, 100, 40);
        pnlHeader.add(btnProperties);
        
        btnTransaction = new JButton("Transactions");
        btnTransaction.setBounds(610, 15, 120, 40);
        pnlHeader.add(btnTransaction);
        
        btnClient = new JButton("Clients");
        btnClient.setBounds(740, 15, 100, 40);
        pnlHeader.add(btnClient);
        
        btnReports = new JButton("Reports");
        btnReports.setBounds(850, 15, 100, 40);
        pnlHeader.add(btnReports);
        
        properties.setBounds(0, 70, 1000, 530);
        transactionPanel.setBounds(0, 70, 1000, 530);
        rcontrols.setBounds(0, 70, 1000, 530);
        client.setBounds(0, 70, 1000, 530);
        
        styleNavButton(btnProperties, true);
        styleNavButton(btnTransaction, false);
        styleNavButton(btnClient, false);
        styleNavButton(btnReports, false);
        
        btnProperties.addActionListener(this);
        btnTransaction.addActionListener(this);
        btnClient.addActionListener(this);
        btnReports.addActionListener(this);           

//        add(properties);
//        add(transactionPanel);
//        add(rcontrols);
//        add(client);

    transactionPanel.setPropertiesGUI(properties);
    transactionPanel.setReportControls(rcontrols);
    transactionPanel.setClientGUI(client);
        
        defPanel = properties;
        add(defPanel);
    }
    
    
    
    public void setPropertiesGUI(propertiesGUI propGui) {
    this.propGui = propGui;
    }

    public void setReportControls(ReportControls reportControls) {
    this.reportControls = reportControls;
    }
    
    public void setclientgui(ClientGUI clientgui) {
    this.clientgui = clientgui;
    }
    

    @Override
    public void actionPerformed(ActionEvent e) {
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
    private void styleNavButton(JButton btn, boolean active) {
        GUITheme.styleButton(btn, active ? GUITheme.ACCENT_BLUE : GUITheme.NAVY_ACTIVE);
    }

    private void setActiveNav(JButton activeBtn) {
        styleNavButton(btnProperties, activeBtn == btnProperties);
        styleNavButton(btnTransaction, activeBtn == btnTransaction);
        styleNavButton(btnClient, activeBtn == btnClient);
        styleNavButton(btnReports, activeBtn == btnReports);
    }
}
    
//    public static void main(String[] args) {
//        SwingUtilities.invokeLater(() -> {
////            new MainFrame().setVisible(true);
//        });
    

    
    
    

