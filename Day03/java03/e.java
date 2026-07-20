package Day03.java03;

import java.util.Scanner;

enum Day {
    Monday,
    Tuesday,
    Wednesday,
    Thursday,
    Friday,
    Saturday,
    Sunday
}

public class e{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day (Monday, Tuesday...): ");
        String input = sc.next();

        Day day = Day.valueOf(input);
        
        int newIndex = (day.ordinal() + 30) % 7;
        Day result = Day.values()[newIndex];

        if (result == Day.Saturday || result ==Day.Sunday) {
            result = Day.Monday;
        }
        System.out.println("Day after 30 days: " + result);
        
        sc.close();
    }
}