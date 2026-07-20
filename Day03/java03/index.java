package Day03.java03;

import java.util.Arrays;
public class index {

    // Static nested class
    static class class1 {

        // Private data members
        private String name;
        private int age;

        // Getter for name
        public String getName() {
            return name;
        }

        // Setter for name
        public void setName(String name) {
            this.name = name;
        }

        // Getter for age
        public int getAge() {
            return age;
        }

        // Setter for age
        public void setAge(int age) {
            this.age = age;
        }

        @Override
        public String toString(){
            return "class1 [name="+name+", age= "+age+"] ";
        }

    }

    public static void main(String[] args) {

        class1 obj = new class1();

        // Set values
        obj.setName("Anurag");
        obj.setAge(23);

        // Get values
        System.out.println("Name: " + obj.getName());
        System.out.println("Age: " + obj.getAge());
        System.out.println(obj);

        int a = 10,b =4;

        System.out.println( (a>b)?1:0);
        System.out.println(obj instanceof class1);

        int[] arr = new int[5];

        arr[0]= 10;
        arr[1]= 60;
        arr[2]= 30;
        arr[3]= 40;
        arr[4]= 50;

        Arrays.sort(arr);
        for(int i:arr){
            System.out.print(i+", ");
        }


    }
}