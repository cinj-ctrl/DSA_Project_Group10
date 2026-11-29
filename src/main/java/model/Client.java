/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


    public class Client {
    private String clientId;
    private String name;
    private String contactInfo;
    private int propertiesowned;
//    public String getClientId;
        
    //CONSTRUCTOR
    public Client(String clientId, String name, String contactInfo, int propertiesowned ){
        this.clientId = clientId;
        this.name = name;
        this.contactInfo = contactInfo;
        this.propertiesowned = propertiesowned;  
    }
    
    //GETTERS AND SETTERS
    public String getClientId() { return clientId; }
    public void setClientId(String clientId) { this.clientId = clientId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getContactInfo() { return contactInfo; }
    public void setContactInfo(String contactInfo) { this.contactInfo = contactInfo; }

    public double getpropertiesowned() { return propertiesowned; }
    public void setpropertiesowned(int propertiesowned) { this.propertiesowned = propertiesowned; }
}

