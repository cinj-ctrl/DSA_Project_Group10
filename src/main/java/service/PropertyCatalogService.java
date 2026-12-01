/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import database.DatabaseConnection;
import ds.PropertyBinarySearch;
import model.Property;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author jobelle
 */
public class PropertyCatalogService {
    public List<Property> getAllProperties() throws SQLException {   //get every property from the database and return them as a list
        List<Property> list = new ArrayList<>();
        String query = "SELECT * FROM properties";
        try (Connection conn = DatabaseConnection.getConnection();     //connect to database, run query and read result
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()){                                       //convert each database row into a property object and add to list
                list.add(new Property(
                    rs.getString("propertyId"),
                    rs.getString("location"),
                    rs.getDouble("price"),
                    rs.getString("status")
                ));
            }
        }
        return list;
}
    public void addProperty(Property p) throws SQLException {                //save a new property into the database
        String query = "INSERT INTO properties VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, p.getPropertyId());
            pstmt.setString(2, p.getLocation());
            pstmt.setDouble(3, p.getPrice());
            pstmt.setString(4, p.getStatus());
            pstmt.executeUpdate();
            
        }
    }
    
    
    public void updateProperty(Property p) throws SQLException {
    String query = "UPDATE properties SET location=?, price=?, status=? WHERE propertyid=?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(query)) {
        pstmt.setString(1, p.getLocation());
        pstmt.setDouble(2, p.getPrice());
        pstmt.setString(3, p.getStatus());
        pstmt.setString(4, p.getPropertyId());
        int rowsAffected = pstmt.executeUpdate();
        if (rowsAffected == 0) {
            throw new SQLException("No property found with ID: " + p.getPropertyId());
        }
    }
}
     public void deleteProperty(String propertyId) throws SQLException {          //remove a property into the database using its ID
        String query = "DELETE FROM properties WHERE propertyId=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, propertyId);
            pstmt.executeUpdate();
        }
    }
     public List<Property> searchByLocation(String keyword) throws SQLException {
    return PropertyBinarySearch.searchByLocation(getAllProperties(), keyword);      //reads all properties from the database
}

     public List<Property> searchByPrice(double price) throws SQLException {
    return PropertyBinarySearch.searchByPrice(getAllProperties(), price);
}
     public void markPropertyAsSold(String propertyId) throws SQLException {
        String query = "UPDATE properties SET status=? WHERE propertyId=?";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query)) {
           pstmt.setString(1, "Sold");
           pstmt.setString(2, propertyId);
           int rowsAffected = pstmt.executeUpdate();
           if (rowsAffected == 0) {
                throw new SQLException("No property found with ID: " + propertyId);
            }
        }
    }
     
     
     
}
     


