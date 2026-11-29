/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package service;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Client;

public class ClientRegistryService {

    public List<Client> getAllClients() throws SQLException {
        List<Client> list = new ArrayList<>();
        String query = "SELECT * FROM clients";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                list.add(new Client(
                    rs.getString("clientid"),
                    rs.getString("name"),
                    rs.getString("contactinfo"),
                    rs.getInt("propertiesowned")
                ));
            }
        }
        return list;
    }

    public void addClient(Client c) throws SQLException {
        String query = "INSERT INTO clients (clientid, name, contactinfo, propertiesowned) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, c.getClientId());
            pstmt.setString(2, c.getName());
            pstmt.setString(3, c.getContactInfo());
            pstmt.setDouble(4, c.getpropertiesowned());
            pstmt.executeUpdate();
        }
    }

    public void updateClient(Client c) throws SQLException {
        String query = "UPDATE clients SET name = ?, contactinfo = ?, propertiesowned = ? WHERE clientid = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, c.getName());
            pstmt.setString(2, c.getContactInfo());
            pstmt.setDouble(3, c.getpropertiesowned());
            pstmt.setString(4, c.getClientId());
            pstmt.executeUpdate();
        }
    }

    public void deleteClient(String clientId) throws SQLException {
        String query = "DELETE FROM clients WHERE clientid = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, clientId);
            pstmt.executeUpdate();
        }
    }
    
    public void incrementPropertiesOwned(String clientId) throws SQLException {
        String query = "UPDATE clients SET propertiesowned = propertiesowned + 1 WHERE clientid = ?";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, clientId);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new SQLException("No client found with ID: " + clientId);
            }
        }
    }
    
    public String getClientNameById(String clientId) throws SQLException {
        String query = "SELECT name FROM clients WHERE clientid = ? LIMIT 1";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, clientId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("name");
                }
            }
        }
        return null;
    }
}