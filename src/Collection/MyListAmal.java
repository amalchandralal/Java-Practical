package collection;

import java.util.ArrayList;

public class MyListAmal {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Amal");
        names.add("Ravi");
        names.add("Sneha");

        System.out.println("Names in the list:");

        for (String name : names) {
            System.out.println(name);
        }
    }
}
