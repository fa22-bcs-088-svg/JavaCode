package DataStructures;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayLists {

    public static void main(String[] args) {
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");

        cars.add(0, "Mazda");

        System.out.println(cars);

        System.out.println(cars.get(0));

        cars.set(0,"Mercedes");
        System.out.println(cars);
        System.out.println(cars.size());

        // Sorting
        System.out.println("sorting....");
        Collections.sort(cars);
        System.out.println("\n\nLoop through Array elements");
        for(String i:cars){
            System.out.println(i);
        }



    }


}
