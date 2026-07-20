package Day03.java03;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class  coll {

    public static void main(String[] args) {

        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Mango");

        // 1. For Loop
        for (int i = 0; i < fruits.size(); i++) {
            System.out.println(fruits.get(i));
        }

        // 2. Enhanced For Loop
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        // 3. While Loop (Index)
        int i = 0;
        while (i < fruits.size()) {
            System.out.println(fruits.get(i));
            i++;
        }

        // 4. While Loop (Iterator)
        Iterator<String> it = fruits.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // 5. Do-While Loop
        int j = 0;
        do {
            System.out.println(fruits.get(j));
            j++;
        } while (j < fruits.size());

        // 6. Iterator
        Iterator<String> iterator = fruits.iterator();
        while (iterator.hasNext()) {
            String fruit = iterator.next();
            System.out.println(fruit);
        }

        // 7. ListIterator (Forward)
        ListIterator<String> listIt = fruits.listIterator();
        while (listIt.hasNext()) {
            System.out.println(listIt.next());
        }

        // 8. ListIterator (Backward)
        while (listIt.hasPrevious()) {
            System.out.println(listIt.previous());
        }

        // 9. forEach() with Lambda
        fruits.forEach(fruit -> System.out.println(fruit));

        // 10. Method Reference
        fruits.forEach(System.out::println);
    }
}