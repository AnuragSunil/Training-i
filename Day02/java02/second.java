package Day02.java02;
import java.util.Scanner;

public class second {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter your name");
        String name = sc.nextLine();
        System.out.println("Enter your age:");
        int age = sc.nextInt();
        System.out.println("Enter your GPA:");
        double gpa = sc.nextDouble();

        System.out.println("Welcome: "+name);
        System.out.println("age:"+age+" gpa:"+gpa);
    }

    
}
