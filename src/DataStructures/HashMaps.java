package DataStructures;// Import the HashMap class
import java.util.HashMap;

//No guranteed order

public class HashMaps {
    public static void main(String[] args) {
        // Create a HashMap object called capitalCities
        HashMap<String, String> capitalCities = new HashMap<String, String>();

        // Add keys and values (Country, City)
        capitalCities.put("England", "London");
        capitalCities.put("India", "New Dehli");
        capitalCities.put("Austria", "Wien");
        capitalCities.put("Norway", "Oslo");
        capitalCities.put("Norway", "Oslo"); // Duplicate
        capitalCities.put("USA", "Washington DC");

        System.out.println(capitalCities);
        for (String i : capitalCities.values()) { //capitalCities.keySet()
            System.out.println(i);
        }

        HashMap<String, Integer> people= new HashMap<>();
        people.put("Pakistan",1);
        people.put("India",2);
        people.put("Afghanistan",4);

        for(String i:people.keySet()){
            System.out.println("Key: "+i +"          Values: "+people.get(i));
        }
    }
}