package gui;

import ds.PropertyQuickSort;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Property;
import service.propertyServices;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.*;

public class ReportControls extends JPanel {

    private JComboBox<String> sortingComboBox;
    private JButton generateReportButton;
    private JTextArea reportArea;

    public ReportControls() {

        // ==========================================
        // WINDOW
        // ==========================================

//        setTitle("Real Estate Management System");
//        setSize(1080, 700);
//        setLocationRelativeTo(null);
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ==========================================
        // MAIN PANEL
        // ==========================================

        JPanel mainPanel =
                new JPanel(new BorderLayout());

        mainPanel.setBackground(Color.WHITE);

        // ==========================================
        // HEADER
        // ==========================================

        JPanel headerPanel =
                new JPanel(new BorderLayout());

        headerPanel.setBackground(
                new Color(24, 34, 45)
        );

        headerPanel.setPreferredSize(
                new Dimension(1080, 84)
        );

        // ------------------------------------------
        // TITLE
        // ------------------------------------------

        JLabel titleLabel =
                new JLabel("RealEstate Pro");

        titleLabel.setForeground(Color.WHITE);

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20
                )
        );

        titleLabel.setBorder(
                BorderFactory.createEmptyBorder(
                        0,
                        20,
                        0,
                        0
                )
        );

        headerPanel.add(
                titleLabel,
                BorderLayout.WEST
        );

        // ------------------------------------------
        // NAVIGATION BUTTONS
        // ------------------------------------------

        JPanel navigationPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT,
                                10,
                                16
                        )
                );

        navigationPanel.setOpaque(false);

        JButton propertiesButton =
                new JButton("Properties");

        JButton clientsButton =
                new JButton("Clients");

        JButton transactionsButton =
                new JButton("Transactions");

        JButton reportsButton =
                new JButton("Reports");

        // Button sizes
        propertiesButton.setPreferredSize(
                new Dimension(96, 32)
        );

        clientsButton.setPreferredSize(
                new Dimension(75, 32)
        );

        transactionsButton.setPreferredSize(
                new Dimension(110, 32)
        );

        reportsButton.setPreferredSize(
                new Dimension(78, 32)
        );

        navigationPanel.add(
                propertiesButton
        );

        navigationPanel.add(
                clientsButton
        );

        navigationPanel.add(
                transactionsButton
        );

        navigationPanel.add(
                reportsButton
        );

        headerPanel.add(
                navigationPanel,
                BorderLayout.EAST
        );

        mainPanel.add(
                headerPanel,
                BorderLayout.NORTH
        );

        // ==========================================
        // CONTENT AREA
        // ==========================================

        JPanel contentPanel =
                new JPanel(new BorderLayout());

        contentPanel.setBackground(Color.WHITE);

        contentPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        15,
                        15,
                        15,
                        15
                )
        );

        // ==========================================
        // REPORT CONTROLS
        // ==========================================

        JPanel reportControlsPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                10,
                                10
                        )
                );

        reportControlsPanel.setBackground(
                Color.WHITE
        );

        reportControlsPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Report Controls"
                )
        );

        // ------------------------------------------
        // METRICS / SORTING LABEL
        // ------------------------------------------

        JLabel metricsLabel =
                new JLabel("Metrics / Sorting:");

        reportControlsPanel.add(
                metricsLabel
        );

        // ------------------------------------------
        // SORTING COMBO BOX
        // ------------------------------------------

        sortingComboBox =
                new JComboBox<>();

        sortingComboBox.addItem(
                "Sort by Price (High to Low)"
        );

        sortingComboBox.addItem(
                "Sort by Price (Low to High)"
        );

        sortingComboBox.addItem(
                "Sort by Location (A-Z)"
        );

        sortingComboBox.setPreferredSize(
                new Dimension(172, 25)
        );

        reportControlsPanel.add(
                sortingComboBox
        );

        // ------------------------------------------
        // GENERATE REPORT BUTTON
        // ------------------------------------------

        generateReportButton =
                new JButton("Generate Report");

        generateReportButton.setPreferredSize(
                new Dimension(125, 25)
        );

        reportControlsPanel.add(
                generateReportButton
        );

        contentPanel.add(
                reportControlsPanel,
                BorderLayout.NORTH
        );

        // ==========================================
        // ANALYTICS SUMMARY
        // ==========================================

        JPanel analyticsPanel =
                new JPanel(new BorderLayout());

        analyticsPanel.setBackground(
                Color.WHITE
        );

        analyticsPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Analytics Summary"
                )
        );

        // ------------------------------------------
        // REPORT TEXT AREA
        // ------------------------------------------

        reportArea =
                new JTextArea();

        reportArea.setEditable(false);

        reportArea.setFont(
                new Font(
                        Font.MONOSPACED,
                        Font.PLAIN,
                        13
                )
        );

        reportArea.setBackground(
                new Color(250, 250, 252)
        );

        reportArea.setForeground(
                new Color(20, 20, 60)
        );

        reportArea.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        5,
                        5,
                        5
                )
        );

        // ------------------------------------------
        // SCROLL PANE
        // ------------------------------------------

        JScrollPane reportScrollPane =
                new JScrollPane(reportArea);

        analyticsPanel.add(
                reportScrollPane,
                BorderLayout.CENTER
        );

        contentPanel.add(
                analyticsPanel,
                BorderLayout.CENTER
        );

        // ==========================================
        // ADD CONTENT TO MAIN PANEL
        // ==========================================

        mainPanel.add(
                contentPanel,
                BorderLayout.CENTER
        );

        // ==========================================
        // DISPLAY EMPTY REPORT AREA
        // ==========================================

        reportArea.setText("");

        // ==========================================
        // ADD MAIN PANEL TO FRAME
        // ==========================================

        add(mainPanel);
/**
 *
 * @author elizabeth mariano
 */
public class ReportControls extends JPanel implements ActionListener{
    
    private JPanel pnlControls, pnlSummary;
    private JLabel lblMetrics, statsLabel;;
    private JComboBox<String> cbSorting;
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnGenerateReport;
    private JTextArea txtSummary;
    private JScrollPane scrollPane;
    private LinkedList<Object> linkedlist;
    private propertyServices properties;
    
    
    public ReportControls(){
        setLayout(null);
        setBackground(Color.white);
        this.properties = new propertyServices();
        
        linkedlist = new LinkedList<>();
        
        pnlControls = new JPanel();
        pnlControls.setLayout(null);
        pnlControls.setBounds(15, 15, 955, 90);
        pnlControls.setBackground(Color.white);
        pnlControls.setBorder(BorderFactory.createTitledBorder("Report COntrols"));
        add(pnlControls);
        
        lblMetrics = new JLabel("Metrics / Sorting:");
        lblMetrics.setBounds(20, 25, 130, 30);
        pnlControls.add(lblMetrics);
        
        statsLabel = new JLabel("Generating Valuation Statistics...");
        statsLabel.setBounds(20, 65, 885, 30);
        statsLabel.setFont(statsLabel.getFont().deriveFont(14f));
        pnlControls.add(statsLabel);
        
        String[] sortingOptions = {
            "Sort by Price (High to Low)",
            "Sort by Price (Low to High)",
            "Sort by Location (A-Z)"
        };
        
        cbSorting = new JComboBox<>(sortingOptions);
        cbSorting.setBounds(155, 27, 250, 25);
        pnlControls.add(cbSorting);
        
        btnGenerateReport = new JButton("Generate Report");
        btnGenerateReport.setBounds(420, 27, 150, 25);
        pnlControls.add(btnGenerateReport);
        
//        pnlSummary = new JPanel();
//        pnlSummary.setLayout(null);
//        pnlSummary.setBounds(15, 115, 955, 400);
//        pnlSummary.setBackground(Color.white);
//        pnlSummary.setBorder(BorderFactory.createTitledBorder("Analytics Summary"));
//        add(pnlSummary);
        
//        txtSummary = new JTextArea();
//        txtSummary.setEditable(false);
//        txtSummary.setLineWrap(true);
//        txtSummary.setWrapStyleWord(true);
//        
//        scrollPane = new JScrollPane(txtSummary);
//        scrollPane.setBounds(10, 25, 930, 360);
//        pnlSummary.add(scrollPane);
        
        String[] columns = {"Property ID", "Location", "Price ($)", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(15, 140, 955, 280);
        add(scrollPane);
        
        btnGenerateReport.addActionListener(this);
        loadReportData();
        
    }
    
    

    // ==============================================
    // MAIN
    // ==============================================

    
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        
        try {
            List<Property> list = properties.getAllProperties();
            String selectedSorting = cbSorting.getSelectedItem().toString().trim();
            
            if (e.getSource() == btnGenerateReport){
                if (selectedSorting.equalsIgnoreCase("Sort by Price (High to Low)")) {
                PropertyQuickSort.sort(list, false);
                updateTableWithList(list);
                JOptionPane.showMessageDialog(this, "Report sorted by Price: Low to High.");
            } else if (selectedSorting.equalsIgnoreCase("Sort by Price (Low to High)")) {
                PropertyQuickSort.sort(list, true);
                updateTableWithList(list);
                JOptionPane.showMessageDialog(this, "Report sorted by Price: High to Low.");
            } else if (selectedSorting.equalsIgnoreCase("Sort by Location (A-Z)")) {
                list.sort(Comparator.comparing(Property::getLocation));
                updateTableWithList(list);
                JOptionPane.showMessageDialog(this, "Report sorted alphabetically by Location.");
            }
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Sorting error: " + ex.getMessage());
        }
    }

    private void updateTableWithList(List<Property> list) {
        tableModel.setRowCount(0);
        double totalValuation = 0;
        int availableCount = 0;

        for (Property p : list) {
            tableModel.addRow(new Object[]{
                p.getPropertyId(),
                p.getLocation(),
                p.getPrice(),
                p.getStatus()
            });
            totalValuation += p.getPrice();
            if ("Available".equalsIgnoreCase(p.getStatus())) {
                availableCount++;
            }
        }
        statsLabel.setText(String.format("Executive Summary — Total Properties: %d | Available: %d | Total Portfolio Value: $%,.2f",
                list.size(), availableCount, totalValuation));
    }
    
    public void loadReportData() {
        tableModel.setRowCount(0);
        try {
            List<Property> list = properties.getAllProperties();
            double totalValuation = 0;
            int availableCount = 0;

            for (Property p : list) {
                tableModel.addRow(new Object[]{
                    p.getPropertyId(),
                    p.getLocation(),
                    p.getPrice(),
                    p.getStatus()
                });
                totalValuation += p.getPrice();
                if ("Available".equalsIgnoreCase(p.getStatus())) {
                    availableCount++;
                }
            }

            statsLabel.setText(String.format("Executive Summary — Total Properties: %d | Available: %d | Total Portfolio Value: $%,.2f",
                    list.size(), availableCount, totalValuation));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error generating report data: " + ex.getMessage());
        }
    }
}
