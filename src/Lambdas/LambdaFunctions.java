package Lambdas;

import java.util.ArrayList;
import java.util.Collections;

interface StringFunction {
    String run(String str);
}
public class LambdaFunctions {
        public static void main(String[] args) {

            ArrayList<Integer> list = new ArrayList<>();

            list.add(5);
            list.add(2);
            list.add(8);
            list.add(1);

            Collections.sort(list, (a, b) -> a - b);

            System.out.println(list);

            StringFunction exclaim = (s) -> s + "!";
            StringFunction ask = (s) -> s + "?";
            printFormatted("Hello", exclaim);
            printFormatted("Hello", ask);
        }

        public static void printFormatted(String str, StringFunction format) {
        String result = format.run(str);
        System.out.println(result);
    }
    }
