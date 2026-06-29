package DataStructures;

import java.util.HashSet;
import java.util.Set;

public class HashSets {

    public static void main(String[] args) {
        HashSet<String> hs= new HashSet<>();
        hs.add("Add");
        hs.add("Paks");
        hs.add("Add");
        hs.add("Pass");
        System.out.println(hs);

        // check if element exists
        boolean check= hs.contains("Paks");
        System.out.printf("Paks exists: "+ check);

        // remove an element
        if (check)
            hs.remove("Paks");

        System.out.println("\n");
        for(String i:hs){   // size()
            System.out.println(i);
        }

        Set<Integer> numbers= new HashSet<>();
        numbers.add(1);
        numbers.add(90);



    }
}
