/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ds;

import model.Client;
import java.util.LinkedList;
import java.util.List;

public class ClientHashTable {   
    private static final int CAPACITY = 17;
    private final LinkedList<Client>[] table;

    @SuppressWarnings("unchecked")
    public ClientHashTable() {
        table = new LinkedList[CAPACITY];
        for (int i = 0; i < CAPACITY; i++) {
            table[i] = new LinkedList<>();
        }
    }

    private int hash(String key) {
        return Math.abs(key.hashCode()) % CAPACITY;
}

    public void put(Client client) {
        int index = hash(client.getClientId());
        for (Client c : table[index]) {
            if (c.getClientId().equals(client.getClientId())) {
                c.setName(client.getName());
                c.setContactInfo(client.getContactInfo());
                c.setpropertiesowned(client.getpropertiesowned());
                return;
            }
        }table[index].add(client);
}

    public Client get(String clientId) {
        int index = hash(clientId);
        for (Client c : table[index]) {
            if (c.getClientId().equals(clientId)) {
            return c;
        }
    }
    return null;
}

    public List<Client> getAllClients() {
    List<Client> all = new LinkedList<>();
        for (LinkedList<Client> bucket : table) {
            all.addAll(bucket);
        }
        return all;
    }
}
