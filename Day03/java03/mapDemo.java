package Day03.java03;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class mapDemo {

    public static void main(String[] args) {

        // =======================
        // HashMap
        // =======================

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Anurag");
        students.put(102, "Rahul");
        students.put(103, "Aman");
        students.put(104, "John");

        System.out.println("HashMap");
        System.out.println(students);

        System.out.println("\nGet Roll No 102 : " + students.get(102));

        students.remove(103);

        System.out.println("\nAfter Removing 103");
        System.out.println(students);

        System.out.println("\nContains Key 101 : " + students.containsKey(101));
        System.out.println("Contains Value Rahul : " + students.containsValue("Rahul"));

        System.out.println("\nSize : " + students.size());

        System.out.println("\nUsing entrySet()");
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("\nUsing keySet()");
        for (Integer key : students.keySet()) {
            System.out.println(key + " -> " + students.get(key));
        }

        System.out.println("\nUsing Lambda");
        students.forEach((k, v) -> System.out.println(k + " -> " + v));


        // =======================
        // HashSet
        // =======================

        HashSet<String> fruits = new HashSet<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Apple"); // Duplicate

        System.out.println("\n\nHashSet");
        System.out.println(fruits);

        System.out.println("\nContains Mango : " + fruits.contains("Mango"));

        fruits.remove("Banana");

        System.out.println("\nAfter Removing Banana");
        System.out.println(fruits);

        System.out.println("\nSize : " + fruits.size());

        System.out.println("\nUsing Enhanced For Loop");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        System.out.println("\nUsing Lambda");
        fruits.forEach(System.out::println);

        System.out.println("\nIs Empty : " + fruits.isEmpty());
    }
}