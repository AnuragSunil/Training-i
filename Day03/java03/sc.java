package Day03.java03;



import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class sc {

    public static void main(String[] args) {

        File f = new File("Day03\\java03\\names.txt");

        try (Scanner sc = new Scanner(f)) {

            while (sc.hasNextLine()) {

                String line = sc.nextLine();

                System.out.println(line);

            }
            sc.close();

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        
    }
}