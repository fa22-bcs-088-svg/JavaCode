package DataStructures;

import java.util.TreeSet;
// Keep all the elements sorted
public class TreeSets {
        public static void main(String[] args) {
            TreeSet<Integer> numbers = new TreeSet<>();
            numbers.add(40);
            numbers.add(10);
            numbers.add(30);
            numbers.add(20);
            numbers.add(20);
            System.out.println("20 exists: "+numbers.contains(20));

            for (int n : numbers) {
                System.out.println(n);
            }
            numbers.remove(20);
            System.out.println("Removing 20");
            for (int n : numbers) {
                System.out.println(n);
            }
        }
}
