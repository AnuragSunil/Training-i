package Day03.java03;

import java.io.File;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

public class filerw {

    public static void main(String[] args) {

        File f = new File("Day03\\java03\\names.txt");

        try (FileReader fr = new FileReader(f)) {

            while (fr.ready()) {

                // read() returns the ASCII/Unicode value of one character
                char ch = (char) fr.read();

                System.out.print(ch);
            }

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}