package Algorithm;

import java.util.ArrayList;
import java.util.Collections;

public class searchArrayList {
        public static void main(String[] args) {
            ArrayList<String> names = new ArrayList<>();
            names.add("Liam");
            names.add("Iman");
            names.add("Ali");
            names.add("Angela");

            Collections.sort(names);
            int index = Collections.binarySearch(names, "Ali");
            System.out.println("Ali is at index: " + index);

            // Wrapper class
                Integer myInta = 100;
                String myString = myInta.toString();
                System.out.println("String: "+myString +" Length:"+myString.length());
                Integer myInt = 5;
                Double myDouble = 5.99;
                Character myChar = 'A';
                System.out.println(myInt);
                System.out.println(myDouble);
                System.out.println(myChar);
        }
}
