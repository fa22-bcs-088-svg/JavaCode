package DataStructures;

import java.util.TreeMap;

public class JavaTreeMaps {
    public static void main(String[] args) {
        TreeMap<String, String> cities = new TreeMap();
        cities.put("US","Washington DC");
        cities.put("UK","England");
        cities.put("Australia","Austria");
        cities.put("Australia","Peru"); // duplicate
        cities.put("Pakistan","Islamabad");


        System.out.println(cities);
        // Print keys
        for (String i : cities.keySet()) {
            System.out.println(i);
        }

    }
}
