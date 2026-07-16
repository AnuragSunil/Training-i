package Day01.java01;

public class first {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        String  name = "Anurag";

        System.out.println(name.charAt(1));
        System.out.println(name.toLowerCase());
        System.out.println(name.toUpperCase());
        System.out.println(name.length());
        System.out.println(name.equals("garunA"));
        System.out.println(name.substring(0,3));

        System.out.println("Sum:"+(a+b));
        System.out.println("Difference:"+(a-b));
        System.out.println("Product:"+(a*b));
        System.out.println("Quotient:"+(a/b));
        System.out.println("Remainder:"+(a%b));

        if(a>b){
            System.out.println("a greater than be");
        }else if(a==b){
            System.out.println("a isequalto b");
        }else{
            System.out.println("a less than b");
        }
    }
}
