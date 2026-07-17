package Day02.java02;
import java.util.Scanner;
import java.util.Arrays;
public class anagram{

    static boolean something(String a,String b){
        if(a.length()!=b.length()){
            return false;
        }
        a=a.toLowerCase();
        b=b.toLowerCase();

        char[] arr1 = a.toCharArray();
        char[] arr2 = b.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);
        return Arrays.equals(arr1,arr2 );
    }
    
    static boolean isAnagram(String a, String b) {

    a = a.toLowerCase();
    b = b.toLowerCase();

    if (a.length() != b.length()) {
        return false;
    }

    int[] count = new int[26];

    for (int i = 0; i < a.length(); i++) {
        count[a.charAt(i) - 'a']++;
        count[b.charAt(i) - 'a']--;
    }

    for (int i = 0; i < 26; i++) {
        if (count[i] != 0) {
            return false;
        }
    }

    return true;
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String 1: ");
        String a = sc.next();

        System.out.println("Enter String 2: ");
        String b = sc.next();
        // System.out.println(something(a,b));
        System.out.println(isAnagram(a, b));

        
        

        


    }
}
