package Day02.java02;

import java.util.Scanner;

public class conditon {
    public static void main(String[] args) {
        // int day = 5;
        // switch(day){
        //     default: System.out.println("not valid");
        //     case 1: System.out.println("monday");break;
        //     case 2: System.out.println("tuesday");break;
        //     case 3: System.out.println("wednesday");break;
        //     case 4: System.out.println("thursday");break;
        //     case 5: System.out.println("friday");break;
        //     case 6: System.out.println("saturday");break;
        //     case 7: System.out.println("sunday");break;
        // }

        //loops in java for,for in each(niche),do while,while
        // String name = "Java progr";

        // System.out.println(name.replace("Java", "python"));
        // for(int i =0;i<=5;i++){
        //     for(int j = 0;j<=5;j++){
        //         if(i>=j){
        //             System.out.print("* ");
        //         }

        //     }
        //     System.out.println();
        // }

        // Scanner sc = new Scanner(System.in);
        // int arr[] = new int[5];
        
        // System.out.println("Enter 5 numbers");
        // arr[0]= sc.nextInt();
        // arr[1]= sc.nextInt();
        // arr[2]= sc.nextInt();
        // arr[3]= sc.nextInt();
        // arr[4]= sc.nextInt();
        // int max = arr[0];
        // int min = arr[0];
        // int sum = arr[0];

        // System.out.println();
        // for(int i = 0;i<=4;i++){
        //     if(arr[i]>max){
        //         max = arr[i];
        //     }
        //     if(arr[i]<max){
        //         min = arr[i];
        //     }
        //     if(i!=0){
        //         sum += arr[i];
        //     }
        // }

        // System.out.println(" "+min+" "+max+" "+sum+" "+sum/5);
        int limit = 50;
        int count =0;

        for(int i = 0;i<=limit;i++){
            boolean isPrime = true;
            for(int j=2;j<i;j++){
                if(i%j==0){
                    isPrime = false;
                    break;
                }
            }
            if(isPrime){
                System.out.print(i+" ");
                count++;
            }
            

        }
        System.out.println();
        System.out.println("No of Primes"+count);

    }

}
