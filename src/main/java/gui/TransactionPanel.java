/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import java.util.LinkedList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.util.List;
import model.Client;
import model.Property;
import model.Transaction;
import service.ClientRegistryService;
import service.propertyServices;
import service.transactionService;
import gui.propertiesGUI;
import gui.ReportControls;
import gui.ClientGUI;
import gui.GUITheme;
import ds.ClientHashTable;

/**
 *
 * @author GRRD
 */
public class TransactionPanel extends JPanel implements ActionListener{
    
    //GUI components
    private JPanel pnlLogTransac, pnlTransacHistory;
    private JLabel lblLogTransac, lblTransacID, lblPropertyID, lblClientID, lblDate, lblTransacHistory;
    private JComboBox<String> cmbClientId, cmbPropertyId;
    private JTextField txfTransacID, txfPropertyID, txfClientID, txfDate;
    private JButton btnLogTransac, btnRefreshPage;
    
    //All three are important for showing frontend data
    private DefaultTableModel tableModel;
    private JTable tblTransacHistory;
    private JScrollPane scrollPane;
    
    //Backend data to be used in database
    private LinkedList<Object> linkedlist;
    private transactionService transacService;
    private propertyServices propService;
    private ClientRegistryService clientservice;
    
    private propertiesGUI propGui;
    private ReportControls reportControls;
    private ClientGUI clientGui;
    private ClientHashTable clientHashTable;
    
    //Name for table column
    private String[] columnNames= {"Transaction ID","Property ID","Client ID - Name","Date"};
    
    public TransactionPanel() {
        
        //Sets bounds as main frame bounds
        setBounds(0,0,1000,600);
        setLayout(null);
        
        this.transacService = new transactionService();
        this.propService = new propertyServices();
        this.clientservice = new ClientRegistryService();
        this.clientHashTable = new ClientHashTable();
        
        //Table model to be displayed to user via scrollPane
        tableModel = new DefaultTableModel(columnNames,0);
        
        //Initializes linked list object
        linkedlist = new LinkedList();
        
        //PANELS
        //Left Panel
        pnlLogTransac = new JPanel();
        pnlLogTransac.setLayout(null);
        pnlLogTransac.setBounds(5, 0, 400, 480);
        pnlLogTransac.setBackground(Color.white);
        pnlLogTransac.setVisible(true);
        add(pnlLogTransac);
        
        //Right Panel
        pnlTransacHistory = new JPanel();
        pnlTransacHistory.setLayout(null);
        pnlTransacHistory.setBounds(420, 0, 560, 480);
        pnlTransacHistory.setBackground(Color.white);
        pnlTransacHistory.setVisible(true);
        add(pnlTransacHistory);
        
        //COMPONENTS
        //Left Panel Labels
        lblLogTransac = new JLabel("Log Transaction");
        lblLogTransac.setBounds(5, 5, 100, 50);
        pnlLogTransac.add(lblLogTransac);
        
        lblTransacID = new JLabel("Transaction ID:");
        lblTransacID.setBounds(20, 100, 100, 50);
        pnlLogTransac.add(lblTransacID);
        
        lblPropertyID = new JLabel("Property ID:");
        lblPropertyID.setBounds(20, 150, 100, 50);
        pnlLogTransac.add(lblPropertyID);
        
        lblClientID = new JLabel("Client ID:");
        lblClientID.setBounds(20, 200, 100, 50);
        pnlLogTransac.add(lblClientID);
        
//        lblDate = new JLabel("Date (YYYY-MM-DD):");
//        lblDate.setBounds(20, 250, 150, 50);
//        pnlLogTransac.add(lblDate);
        
        //Left Panel Text Fields
        txfTransacID = new JTextField();
        txfTransacID.setBounds(170, 115, 200, 20);
        pnlLogTransac.add(txfTransacID);
        
        
        //COMBO BOX OPTIONS ARE TEMPORARY UNTIL PROPERTY AND CLIENT DATA CAN BE ACCESSED IS IMPLEMENTED
        cmbPropertyId = new JComboBox<>();
        cmbPropertyId.setBounds(170, 165, 200, 20);
        pnlLogTransac.add(cmbPropertyId);
        
        cmbClientId = new JComboBox<>(columnNames);
        cmbClientId.setBounds(170, 215, 200, 20);
        pnlLogTransac.add(cmbClientId);
        
//        txfDate = new JTextField();
//        txfDate.setBounds(170, 265, 200, 20);
//        pnlLogTransac.add(txfDate);
        
        //Left Panel Button
        btnLogTransac = new JButton("Log Transaction");
        btnLogTransac.setBounds(50, 330, 280, 30);
        pnlLogTransac.add(btnLogTransac);
        
        btnRefreshPage = new JButton("Refresh Page");
        btnRefreshPage.setBounds(50, 380, 280, 30);
        pnlLogTransac.add(btnRefreshPage);
        
        //Right Panel Label
        lblTransacHistory = new JLabel("Transaction History");
        lblTransacHistory.setBounds(5, 5, 150, 50);
        pnlTransacHistory.add(lblTransacHistory);
        
        //Right Panel Table
        tblTransacHistory = new JTable(tableModel);
        scrollPane = new JScrollPane(tblTransacHistory);
        
            //disables editing
        tblTransacHistory.setEnabled(false);
        
            //Disables reordering of columns (idk why enabled yan by default)
        tblTransacHistory.getTableHeader().setReorderingAllowed(false);
            //Disables resizing of columns
        tblTransacHistory.getTableHeader().setResizingAllowed(false);
        
            //Bounds and add table to panels
        scrollPane.setBounds(10, 50,540,420);
        pnlTransacHistory.add(scrollPane);
        
        //Adds action listener to button
        btnLogTransac.addActionListener(this);
        btnRefreshPage.addActionListener(this);
        
        setBackground(GUITheme.BG_CANVAS);
        GUITheme.styleCardPanel(pnlLogTransac);
        GUITheme.styleCardPanel(pnlTransacHistory);

        GUITheme.styleComboBox(cmbPropertyId);
        GUITheme.styleComboBox(cmbClientId);

        GUITheme.styleButton(btnLogTransac, GUITheme.NAVY_PRIMARY);
        GUITheme.styleButton(btnRefreshPage, GUITheme.NAVY_PRIMARY);

        GUITheme.styleTable(tblTransacHistory, scrollPane);
        
        loadDataTable();
        
    }
    
    public void setPropertiesGUI(propertiesGUI propGui) {
    this.propGui = propGui;}
    
    public void setReportControls(ReportControls reportControls) {
        this.reportControls = reportControls;}
    
    public void setClientGUI(ClientGUI clientGui) {
        this.clientGui = clientGui;}

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnLogTransac){
            
            try{
            //Gets value from text fields and turn them into strings
            
            
            String transacID = txfTransacID.getText().trim();
            String selectedProperty = cmbPropertyId.getSelectedItem().toString();
            String propertyID = selectedProperty.split(" - ")[0].trim();
            String selectedClient = cmbClientId.getSelectedItem().toString();
            String clientID = selectedClient.split(" - ")[0].trim();
            String date = LocalDate.now().toString();

               
            
            //If all the text fields have text then do this:
            if (!transacID.isEmpty() && !propertyID.isEmpty() && !clientID.isEmpty() && !date.isEmpty()){
                
                
                //FUNCTION THAT ADDS INPUT TO TABLE
                logTransaction(transacID, propertyID, clientID, date);
                
                    
                
            }
            //If at least ONE text field is empty: display error message:
            else{
                JOptionPane.showMessageDialog(this, "Please complete all fields", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NullPointerException nullEx){
                    JOptionPane.showMessageDialog(this, "Please complete all fields", "Error", JOptionPane.ERROR_MESSAGE);
                }
        }
        
        else if(e.getSource() == btnRefreshPage){
            loadDataTable();
        }
    }
    
    public void loadDataTable(){
        tableModel.setRowCount(0);
        cmbClientId.removeAllItems();
        cmbPropertyId.removeAllItems();
        
        try {
        clientHashTable = new ClientHashTable();
        List<Client> client = clientservice.getAllClients();
        for (Client c : client) {
            clientHashTable.put(c);
            cmbClientId.addItem(c.getClientId() + " - " + c.getName());
        }

        List<Transaction> transacList = transacService.getAllTransactions();
        for (Transaction t : transacList) {
            String clientId = t.getClientId();
            Client matchedClient = clientHashTable.get(clientId);
            String clientName = (matchedClient != null && matchedClient.getName() != null)
                    ? matchedClient.getName()
                    : "Unknown Client";
            String clientLabel = clientId + " - " + clientName;

            tableModel.addRow(new Object[]{
                t.getTransactionId(),
                t.getPropertyId(),
                clientLabel,
                t.getDate()
            });
        }
            
            
            
            List<Property> properties = propService.getAllProperties();
            for(Property p : properties){
                if ("Available".equalsIgnoreCase(p.getStatus())) {
                    cmbPropertyId.addItem(p.getPropertyId() + " - " + p.getLocation() + " ($" + p.getPrice() + ")");
                }
            }
            
            
        }catch(Exception ex){
            JOptionPane.showMessageDialog(this, "Error occured in processing transaction. Please try again. "+ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void logTransaction(String transac, String property,String client, String date){
               
        try{
                
                Transaction transacObj = new Transaction(transac, property, client, date);
                transacService.addTransaction(transacObj);
                propService.markPropertyAsSold(property);
                loadDataTable();
                clientservice.incrementPropertiesOwned(client);
                
                //Gets string from text fields and adds them to row object
                Object[] row = {transac, property, client, date};
                
                //Adds data to DefaultTableModel to be displayed in frontend
//                tableModel.addRow(row);
                
                //Adds data to LinkedList to be stores in backend
                linkedlist.add(Arrays.toString(row));

            if (propGui != null) {propGui.loadDataTable();}
            
            if (reportControls != null) {reportControls.loadReportData();}
            
            if (clientGui != null) {clientGui.loadClients();}

            txfTransacID.setText("");
            if (cmbClientId.getItemCount() > 0) {
                cmbClientId.setSelectedIndex(0);
            }
            if (cmbPropertyId.getItemCount() > 0) {
                cmbPropertyId.setSelectedIndex(0);
            }

                
//                
//                //Clears textFields and sets selected index for combo boxes to zero
//                txfTransacID.setText("");
//                cmbClientId.setSelectedIndex(0);
//                cmbPropertyId.setSelectedIndex(0);
                
                
                //Check linked list value FOR DEBUGGING
                    //System.out.println(linkedlist);

                

                JOptionPane.showMessageDialog(this, "Transaction success!");
                    
             } catch(Exception ex){
                 JOptionPane.showMessageDialog(this, "Error occured in processing transaction. Please try again. "+ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
             }
    }
    
    
}
