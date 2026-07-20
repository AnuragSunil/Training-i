package Day03.java03;

import java.util.Scanner;

class CustomException extends RuntimeException{
    public CustomException(String message){
        super(message);
    }
    public CustomException(String message,Throwable cause){
        super(message,cause);
    }
}

public class exception{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int input = sc.nextInt();

        try {
            System.out.println(input/0);
        } catch (CustomException e) {
            System.out.println("dumbasss, who divides by 0");
        }
        finally{
            System.out.println("hope you grow some brains");
        }

        
        sc.close();
    }
}