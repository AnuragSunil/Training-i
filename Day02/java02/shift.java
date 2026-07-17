package Day02.java02;
import java.util.Scanner;

public class shift{

     // Method to rotate the array left by d positions
    public static int[] leftRotate(int[] arr, int d) {

        int n = arr.length;

        // Handles cases where d > array length
        d = d % n;

        // Temporary array to store rotated elements
        int[] temp = new int[n];

        // Copy elements in rotated order
        for (int i = 0; i < n; i++) {
            temp[i] = arr[(i + d) % n];
        }

        return temp;
    }
        // Method to print the array
    public static void printArray(int[] arr) {

        for (int num : arr) {
            System.out.print(num + " ");
        }

        System.out.println();
    }
    public static void main(String[] args) {
        // int arr[] = {1,2,3,4,5};

        // int n =3;
        // while(n!=0){
        //     int first = arr[0];

        // // Shift all elements left
        // for (int i = 0; i < arr.length - 1; i++) {
        //     arr[i] = arr[i + 1];
        // }

        // // Put the first element at the end
        // arr[arr.length - 1] = first;

        // // Print the array
        
        //     n-=1;
        // }
        // for(int i = 0;i<arr.length;i++){
        //     System.out.print(arr[i]+" ");
        // }
        int[] arr = {1, 2, 3, 4, 5};
        int d = 3;

        arr = leftRotate(arr, d);

        printArray(arr);
        
    }

    
}
