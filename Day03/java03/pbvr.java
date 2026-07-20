package Day03.java03;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
public class pbvr {

    // Pass-by-value using varargs (int...)
    static int findMax(int... nums) {

        int max = nums[0];

        for (int num : nums) {
            if (num > max) {
                max = num;
            }
        }

        return max;
    }

    // Java passes the REFERENCE by value.
    // We modify the original ArrayList by adding the minimum element.
    static void findMin(ArrayList<Integer> nums) {

        int min = nums.get(0);

        for (int num : nums) {
            if (num < min) {
                min = num;
            }
        }

        // Modifies the original object
        nums.add(min);
    }

    public static void main(String[] args) {

        // -------- Pass-by-value Example --------
        int max = findMax(12, 45, 7, 89, 23);

        System.out.println("Maximum = " + max);

        // -------- Object Example --------
        ArrayList<Integer> list = new ArrayList<>();

        list.add(12);
        list.add(45);
        list.add(7);
        list.add(89);
        list.add(23);

        System.out.println("Before Method : " + list);

        findMin(list);

        System.out.println("After Method  : " + list);

        // Date d = new Date();

        LocalDate today = LocalDate.now();

        LocalDate futurDate = today.plusDays(5);
        System.out.println(futurDate);

        

    }
}