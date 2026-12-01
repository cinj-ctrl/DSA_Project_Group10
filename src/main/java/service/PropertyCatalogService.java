package service;

import database.DatabaseConnection;
import ds.PropertyBinarySearch;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Property;

/**
 *
 * @author jobelle
 */
public class PropertyCatalogService {

    public List<Property> getAllProperties() throws SQLException {
        List<Property> list = new ArrayList<>();
        String query = "SELECT * FROM properties WHERE isDeleted = 0";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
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

    public void addProperty(Property property) throws SQLException {
        String checkActiveSql = "SELECT COUNT(*) FROM properties WHERE propertyId = ? AND isDeleted = 0";
        String checkDeletedSql = "SELECT COUNT(*) FROM properties WHERE propertyId = ? AND isDeleted = 1";
        String insertSql = "INSERT INTO properties (propertyId, location, price, status, isDeleted) VALUES (?, ?, ?, ?, 0)";
        String restoreSql = "UPDATE properties SET location = ?, price = ?, status = ?, isDeleted = 0 WHERE propertyId = ?";

        try (Connection conn = DatabaseConnection.getConnection()) {
            try (PreparedStatement psActive = conn.prepareStatement(checkActiveSql)) {
                psActive.setString(1, property.getPropertyId());
                try (ResultSet rs = psActive.executeQuery()) {
                    if (rs.next() && rs.getInt(1) > 0) {
                        throw new SQLException("Property ID '" + property.getPropertyId() + "' is already active.");
                    }
                }
            }

            boolean hasDeletedRow = false;
            try (PreparedStatement psDeleted = conn.prepareStatement(checkDeletedSql)) {
                psDeleted.setString(1, property.getPropertyId());
                try (ResultSet rs = psDeleted.executeQuery()) {
                    if (rs.next() && rs.getInt(1) > 0) {
                        hasDeletedRow = true;
                    }
                }
            }

            if (hasDeletedRow) {
                try (PreparedStatement psRestore = conn.prepareStatement(restoreSql)) {
                    psRestore.setString(1, property.getLocation());
                    psRestore.setDouble(2, property.getPrice());
                    psRestore.setString(3, property.getStatus());
                    psRestore.setString(4, property.getPropertyId());
                    psRestore.executeUpdate();
                }
            } else {
                try (PreparedStatement psInsert = conn.prepareStatement(insertSql)) {
                    psInsert.setString(1, property.getPropertyId());
                    psInsert.setString(2, property.getLocation());
                    psInsert.setDouble(3, property.getPrice());
                    psInsert.setString(4, property.getStatus());
                    psInsert.executeUpdate();
                }
            }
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

    public void deleteProperty(String propertyId) throws SQLException {
        String query = "DELETE FROM properties WHERE propertyId=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, propertyId);
            pstmt.executeUpdate();
        }
    }

    public List<Property> searchByLocation(String keyword) throws SQLException {
        return PropertyBinarySearch.searchByLocation(getAllProperties(), keyword);
    }

    public List<Property> searchByPrice(String keyword) throws SQLException {
        return PropertyBinarySearch.searchByPrice(getAllProperties(), keyword);
    }

//    public List<Property> searchByPrice(double price) throws SQLException {
//        return PropertyBinarySearch.searchByPrice(getAllProperties(), price);
//    }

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