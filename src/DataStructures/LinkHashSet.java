package DataStructures;

import java.util.LinkedHashSet;

public class LinkHashSet {
    public static void main(String[] args) {
        LinkedHashSet<String> lhs= new LinkedHashSet<>();
        lhs.add("Volvo");
        lhs.add("BMW");
        lhs.add("Ford");

        System.out.println(lhs);

        lhs.contains("Mazda");
        lhs.remove("Volvo");






    }
}
