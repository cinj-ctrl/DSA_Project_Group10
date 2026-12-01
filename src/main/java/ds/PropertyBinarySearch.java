/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ds;

import model.Property;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
/**
 *
 * @author jobelle
 */
public class PropertyBinarySearch {

    public static List<Property> searchByLocation(List<Property> properties, String keyword) {  // Binary search by LOCATION 
        List<Property> sorted = new ArrayList<>(properties);
        sorted.sort(Comparator.comparing(p -> p.getLocation().toLowerCase()));   //binary search works on a sorted list, so sort first

        String key = keyword.toLowerCase();
        int low = 0, high = sorted.size();    //low is the start of the list and high is the end
        while (low < high) {                 //keep checking while there is still left to check, mid is the middle of what's left
            int mid = (low + high) / 2;
            if (sorted.get(mid).getLocation().toLowerCase().compareTo(key) < 0) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        List<Property> results = new ArrayList<>();
        for (int i = low; i < sorted.size()          //collect every property whose location starts with what typed
                && sorted.get(i).getLocation().toLowerCase().startsWith(key); i++) {
            results.add(sorted.get(i));
        }
        return results;
    }

    
    public static List<Property> searchByPrice(List<Property> properties, String rawQuery) {
        String cleaned = rawQuery.replace(",", "").trim();
        List<Property> sorted = new ArrayList<>(properties);
        sorted.sort(Comparator.comparingDouble(Property::getPrice));

        List<Property> results = new ArrayList<>();

        try {
            double target = Double.parseDouble(cleaned);
            int low = 0, high = sorted.size();
            while (low < high) {
                int mid = (low + high) / 2;
                if (sorted.get(mid).getPrice() < target) {
                    low = mid + 1;
                } else {
                    high = mid;
                }
            }
            for (int i = low; i < sorted.size() && sorted.get(i).getPrice() == target; i++) {
                results.add(sorted.get(i));
            }
            if (!results.isEmpty()) {
                return results;
            }
        } catch (NumberFormatException ignored) {
            // Fall through to prefix match while typing partial numbers
        }

        java.text.DecimalFormat df = new java.text.DecimalFormat("#,##0.##");
        for (Property p : sorted) {
            String plainNum = (p.getPrice() == (long) p.getPrice())
                    ? String.valueOf((long) p.getPrice())
                    : String.valueOf(p.getPrice());
            String formattedNum = df.format(p.getPrice()).replace(",", "");

            if (plainNum.startsWith(cleaned) || formattedNum.startsWith(cleaned)) {
                results.add(p);
            }
        }
        return results;
    }
}

