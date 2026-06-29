package DataStructures;

import java.util.Collections;
import java.util.LinkedList;

public class LinkedL {

    public static void main(String[] args) {
        var newCar = new LinkedList<Integer>();
        newCar.addFirst(1);
        newCar.addFirst(2);
        newCar.addFirst(3);
        newCar.addFirst(5);
        newCar.addFirst(6);
        newCar.addFirst(12);
        newCar.addFirst(23);
        newCar.addFirst(0);

        Collections.sort(newCar);
        // reverse sorting
        Collections.sort(newCar, Collections.reverseOrder());
//        for (int i : newCar) {
//            System.out.println(i);
//        }
        newCar.add(32);
        for(int i=0; i<newCar.size(); i++){
            System.out.println(newCar.get(i));
        }
    }

}
