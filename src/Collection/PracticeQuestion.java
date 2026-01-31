package Collection;

import java.util.*;

public class PracticeQuestion{
    public static void main(String[] args) {
        ArrayList<Integer> numbers =
                new ArrayList<>(Arrays.asList(1,1,3,3,5,5,6,6,6,7,7,7));

        ArrayList<Integer> unique = new ArrayList<>();
        for (int n : numbers) {
            if (!unique.contains(n)) unique.add(n);
        }
        System.out.println(unique);
    }
}
