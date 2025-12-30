package Simple;


import java.util.ArrayList;
import java.util.List;

public class IntString {
    public static void main(String[] args) {

        // Step 1: Create a list that can store any type
        List<Object> list = new ArrayList<>();

        // Step 2: Add integers and strings
        list.add(10);
        list.add("Apple");
        list.add(20);
        list.add("Banana");
        list.add(30);
        list.add("Orange");

        // Step 3: Print Integers
        System.out.println("Integers in the list:");
        for (Object obj : list) {
            if (obj instanceof Integer) {
                System.out.println(obj);
            }
        }

        // Step 4: Print Strings
        System.out.println("\nStrings in the list:");
        for (Object obj : list) {
            if (obj instanceof String) {
                System.out.println(obj);
            }
        }
    }
}
