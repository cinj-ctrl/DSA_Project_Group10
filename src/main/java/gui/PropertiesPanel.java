
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

/**
 *
 * @author jobelle
 */
import model.Property;
import service.PropertyCatalogService;
import ds.PropertyBST;
import gui.GUITheme;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.LinkedList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
/**
 *
 * @author jobelle
 */
public class PropertiesPanel extends JPanel implements ActionListener{
    
   
   // UI components
   private JButton btnAdd, btnUpdate, btnDelete, btnRefresh, btnSort, btnClearForm;
   private JLabel panLabel, propertyDetail, propertyID, Location, Price, Status, PropertyReg, searchBy;
   private JPanel panelLeft, panRight;
   private JTextField txtID, txtloc, txtprice, txtSearch;
   private JComboBox<String> cbStatus, cbSearchBy;
   private JTable regTable;
   private DefaultTableModel tmodel;
   private JScrollPane scrollpane;
   private LinkedList <Object> lkdlist;
   private PropertyCatalogService propServ;
   private String[] column= {"Property ID","Location","Price ($)","Status"};
   private boolean UpdatingTable = false;
   
    
    
    PropertiesPanel(){
        
        setSize(1000, 600);
        setLayout(null);
        
        this.propServ = new PropertyCatalogService();
        
        tmodel = new DefaultTableModel(column, 0){
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
        
        lkdlist = new LinkedList();
        
        panelLeft = new JPanel();
        panelLeft.setLayout(null);
        panelLeft.setBounds(5, 0, 400, 480);
        panelLeft.setBackground(Color.white);
        add(panelLeft);
        
        panRight = new JPanel();
        panRight.setLayout(null);
        panRight.setBounds(420, 0, 560, 480);
        panRight.setBackground(Color.white);
        add(panRight);
        
        //Left panel
        propertyDetail = new JLabel("Property Details");
        propertyDetail.setBounds(10, 10, 150, 30);
        panelLeft.add(propertyDetail);
        
        propertyID = new JLabel("Property ID:");
        propertyID.setBounds(20, 70, 110, 30);
        panelLeft.add(propertyID);
        
        txtID = new JTextField();
        txtID.setBounds(140, 70, 220, 25);
        panelLeft.add(txtID);
        
        Location = new JLabel("Location:");
        Location.setBounds(20, 120, 110, 30);
        panelLeft.add(Location);
        
        txtloc = new JTextField();
        txtloc.setBounds(140, 120, 220, 25);
        panelLeft.add(txtloc);
        
        Price = new JLabel("Price:");
        Price.setBounds(20, 170, 110, 30);
        panelLeft.add(Price);
        
        txtprice = new JTextField();
        txtprice.setBounds(140, 170, 220, 25);
        panelLeft.add(txtprice);
        
        Status = new JLabel("Status:");
        Status.setBounds(20, 220, 120, 30);
        panelLeft.add(Status);
        String[] statusOpt = {"Available","Pending"};
        
        cbStatus = new JComboBox<>(statusOpt);
        cbStatus.setBounds(140, 220, 220, 25);
        panelLeft.add(cbStatus);
        
        btnAdd = new JButton("Add");
        btnAdd.setBounds(50, 275, 80, 30);
        panelLeft.add(btnAdd);
        
        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(150, 275, 80, 30);
        panelLeft.add(btnUpdate);
        
        btnDelete = new JButton("Delete");
        btnDelete.setBounds(250, 275, 80, 30);
        panelLeft.add(btnDelete);
        
        btnClearForm = new JButton("Clear Fields");
        btnClearForm.setBounds(50, 320, 135, 30);
        btnClearForm.addActionListener(this);
        panelLeft.add(btnClearForm);
        
        btnSort = new JButton("Sort (Price)");
        btnSort.setBounds(195, 320, 135, 30);
        panelLeft.add(btnSort);
        
        
         //Right panel
        PropertyReg = new JLabel("Property Registry");
        PropertyReg.setBounds(10, 5, 150, 33);
        panRight.add(PropertyReg);
        
        searchBy = new JLabel("Search By:");
        searchBy.setBounds(10, 40, 80, 25);
        panRight.add(searchBy);

        cbSearchBy = new JComboBox<>(new String[]{"Location", "Price"});
        cbSearchBy.setBounds(85, 40, 100, 25);
        cbSearchBy.addActionListener(e -> filterPropertiesLive());
        panRight.add(cbSearchBy);

        txtSearch = new JTextField();
        txtSearch.setBounds(195, 40, 210, 25);
        txtSearch.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                filterPropertiesLive();
            }

            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                filterPropertiesLive();
            }

            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                filterPropertiesLive();
            }
        });
        panRight.add(txtSearch);

        btnRefresh = new JButton("Refresh");
        btnRefresh.setBounds(415, 40, 134, 25);
        panRight.add(btnRefresh);
        
        //Table
        regTable = new JTable (tmodel);
        scrollpane = new JScrollPane(regTable);
        regTable.getTableHeader().setReorderingAllowed(false);
        regTable.getTableHeader().setResizingAllowed(false);
        scrollpane.setBounds(10, 70, 540, 400);
        panRight.add(scrollpane);
        
        regTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                
                int row = regTable.getSelectedRow();
                if (row != -1) {
                    txtID.setText(tmodel.getValueAt(row, 0).toString());
                    txtloc.setText(tmodel.getValueAt(row, 1).toString());
                    txtprice.setText(tmodel.getValueAt(row, 2).toString());
                    cbStatus.setSelectedItem(tmodel.getValueAt(row, 3).toString());
                    txtID.setEditable(false);
                }
            }
        });

   
        btnAdd.addActionListener(this);
        btnDelete.addActionListener(this);
        btnUpdate.addActionListener(this);
        btnRefresh.addActionListener(this);
        btnSort.addActionListener(this);
        
        setBackground(GUITheme.BG_CANVAS);
        GUITheme.styleCardPanel(panelLeft);
        GUITheme.styleCardPanel(panRight);

        GUITheme.styleComboBox(cbStatus);
        GUITheme.styleComboBox(cbSearchBy);
        
        GUITheme.styleButton(btnAdd, GUITheme.NAVY_PRIMARY);
        GUITheme.styleButton(btnUpdate, GUITheme.NAVY_PRIMARY);
        GUITheme.styleButton(btnDelete, GUITheme.NAVY_PRIMARY);
        GUITheme.styleButton(btnSort, GUITheme.NAVY_PRIMARY);
        GUITheme.styleButton(btnClearForm, GUITheme.NAVY_PRIMARY);
        GUITheme.styleButton(btnRefresh, GUITheme.NAVY_PRIMARY);

        GUITheme.styleTable(regTable, scrollpane);

        
        loadDataTable();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
       if (e.getSource()== btnAdd){
           String propid = txtID.getText().trim();
           String loc = txtloc.getText().trim();
           String propertyprice = txtprice.getText().trim();
           String status = cbStatus.getSelectedItem().toString();
           
            if (propid.isEmpty() || loc.isEmpty() || propertyprice.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill required fields.");
                return;
            }
                
            try {     
                long price = Long.parseLong(propertyprice);
                Property p = new Property(propid, loc, price, status);
                propServ.addProperty(p);

                loadDataTable();
                clearFields();

                JOptionPane.showMessageDialog(this, "Property added successfully!");
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,"Please enter a valid number for Properties Owned .","Input Error",JOptionPane.WARNING_MESSAGE);
                    
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }

       
       else if (e.getSource()==btnDelete){
           int selectedRow = regTable.getSelectedRow();
                if(selectedRow==-1){                          // nothing selected
                    JOptionPane.showMessageDialog(this, "Please Select A Property To Delete", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this property?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    String p = tmodel.getValueAt(selectedRow, 0).toString();
  
                try {   
                    propServ.deleteProperty(p);              // delete from the database
                    tmodel.removeRow(selectedRow);            // delete from the table
                    clearFields();
                    JOptionPane.showMessageDialog(this, "Property deleted.");
               
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                }
            }
        }         
       
       
       else if(e.getSource()==btnUpdate){
           int selectedRow = regTable.getSelectedRow();
                if(selectedRow==-1){
                    JOptionPane.showMessageDialog(this, "Please Select A Property To Update", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                try {
                    if (txtID.getText().trim().isEmpty() || txtloc.getText().trim().isEmpty() || txtprice.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(this, "Please Fill All Property Details FIrst", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    
                    Property p = new Property(
                    txtID.getText().trim(),
                    txtloc.getText().trim(),
                    Double.parseDouble(txtprice.getText().trim()),
                    cbStatus.getSelectedItem().toString()
                    );
                    
                    propServ.updateProperty(p);              //update the database
                    loadDataTable();
                    clearFields();
                
                    JOptionPane.showMessageDialog(this, "Property updated successfully!");
  
                } catch (NumberFormatException ex) {                   
                    JOptionPane.showMessageDialog(this, "Error: Price must be a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
                    
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        } 
    
    
        else if (e.getSource() == btnSort) {
            try {
                List<Property> list = propServ.getAllProperties();
                PropertyBST bst = new PropertyBST();
                java.text.DecimalFormat priceFormat = new java.text.DecimalFormat("#,##0.##");

                for (Property p : list) {
                    bst.insert(p); // put every property into the tree
                }
                List<Property> sorted = bst.inOrderTraversal(); // reading the tree in order gives a sorted list
                tmodel.setRowCount(0);

                for (Property p : sorted) {
                    tmodel.addRow(new Object[]{p.getPropertyId(),p.getLocation(),priceFormat.format(p.getPrice()),p.getStatus()});
                }
                JOptionPane.showMessageDialog(this, "Properties sorted by price!");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error sorting: " + ex.getMessage());
            }
        }
        
        
        else if (e.getSource() == btnRefresh) {
            txtSearch.setText("");
            loadDataTable();
        }

        
       else if (e.getSource() == btnClearForm) {
            clearFields();
        }
       
    }
    
    
    private void clearFields() {
        UpdatingTable = true;
        try {
            regTable.clearSelection();
        } finally {
            UpdatingTable = false;
        }
            txtID.setText("");
            txtloc.setText("");
            txtprice.setText("");
            cbStatus.setSelectedIndex(0);
            txtID.setEditable(true);
            txtID.requestFocusInWindow();
    }
    
    private void filterPropertiesLive() {
        String keyword = txtSearch.getText().trim();
        if (keyword.isEmpty()) {
            loadDataTable();
            return;
        }
        try {
            List<Property> found;
            if ("Price".equals(cbSearchBy.getSelectedItem())) {
                found = propServ.searchByPrice(keyword);
            } else {
                found = propServ.searchByLocation(keyword);
            }
            tmodel.setRowCount(0);
            for (Property p : found) {
                java.text.DecimalFormat priceFormat = new java.text.DecimalFormat("#,##0.##");
                    tmodel.addRow(new Object[]{
                    p.getPropertyId(),
                    p.getLocation(),
                    priceFormat.format(p.getPrice()),
                    p.getStatus()
                });
            }
        } catch (NumberFormatException nfe) {
            // Ignore while typing partial or non-numeric price text
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error searching: " + ex.getMessage());
        }
    }
    
    public void loadDataTable(){
        tmodel.setRowCount(0);
     
        try{
            List<Property> propertyList = propServ.getAllProperties();
            for(Property p : propertyList){
                java.text.DecimalFormat priceFormat = new java.text.DecimalFormat("#,##0.##");
                    tmodel.addRow(new Object[]{
                    p.getPropertyId(),
                    p.getLocation(),
                    priceFormat.format(p.getPrice()),
                    p.getStatus()
                }); 
            }

        }catch(Exception ex){
            JOptionPane.showMessageDialog(this, "Error occured in processing properties. Please try again. "+ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }    
}
            
                
    
    



                
