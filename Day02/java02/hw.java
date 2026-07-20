package Day02.java02;

import java.util.Scanner;

public class hw {

    /*
     * Recursive (Brute Force) Solution
     *
     * partition(remaining, maxAllowed)
     *
     * Meaning:
     * "How many ways can I partition 'remaining'
     * using numbers up to 'maxAllowed'?"
     */
    public static int partition(int remaining, int maxAllowed) {

        // Impossible case:
        // Remaining became negative OR no numbers are left to use.
        // This path does not form a valid partition.
        if (remaining < 0 || maxAllowed == 0) {
            return 0;
        }

        // Success!
        // We have exactly reached the required sum.
        // This is ONE complete partition.
        if (remaining == 0) {
            return 1;
        }

        /*
         * Two choices:
         *
         * 1) Use maxAllowed
         *      remaining decreases
         *      maxAllowed stays the same because we can reuse numbers.
         *
         * 2) Skip maxAllowed
         *      remaining stays same
         *      move to a smaller number.
         *
         * Total partitions =
         * partitions from choice 1
         * +
         * partitions from choice 2
         */
        return partition(remaining - maxAllowed, maxAllowed)
                + partition(remaining, maxAllowed - 1);
    }

    /*
     * Dynamic Programming Solution
     *
     * dp[i][j]
     *
     * Meaning:
     * Number of partitions of 'i'
     * using numbers up to 'j'
     */
    public static int dPartition(int n) {

        // Create DP table
        int[][] dp = new int[n + 1][n + 1];

        /*
         * Base Case:
         *
         * There is exactly ONE way to partition 0.
         *
         * Choose nothing.
         *
         * So:
         * dp[0][0]
         * dp[0][1]
         * dp[0][2]
         * ...
         * are all 1.
         */
        for (int j = 0; j <= n; j++) {
            dp[0][j] = 1;
        }

        /*
         * Java already fills everything else with 0.
         *
         * Therefore:
         *
         * dp[1][0]
         * dp[2][0]
         * ...
         *
         * automatically become 0.
         */

        // Fill the remaining cells one by one.
        for (int remaining = 1; remaining <= n; remaining++) {

            for (int maxAllowed = 1; maxAllowed <= n; maxAllowed++) {

                /*
                 * Can we use maxAllowed?
                 *
                 * Example:
                 * remaining = 5
                 * maxAllowed = 3
                 *
                 * Yes.
                 *
                 * We have TWO choices:
                 *
                 * Use 3
                 * OR
                 * Skip 3
                 */
                if (maxAllowed <= remaining) {

                    /*
                     * Use maxAllowed:
                     *
                     * remaining becomes
                     * remaining - maxAllowed
                     *
                     * maxAllowed stays same because
                     * we can reuse the same number.
                     *
                     * Skip maxAllowed:
                     *
                     * remaining stays same
                     * move to smaller numbers.
                     */

                    dp[remaining][maxAllowed] =
                            dp[remaining - maxAllowed][maxAllowed]
                                    + dp[remaining][maxAllowed - 1];

                } else {

                    /*
                     * Example:
                     *
                     * remaining = 2
                     * maxAllowed = 5
                     *
                     * We cannot use 5 because it is larger than
                     * the remaining sum.
                     *
                     * Therefore the ONLY option is
                     * to ignore 5.
                     */

                    dp[remaining][maxAllowed] =
                            dp[remaining][maxAllowed - 1];
                }
            }
        }

        /*
         * Final answer:
         *
         * Number of partitions of n
         * using numbers up to n.
         */
        return dp[n][n];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int a = sc.nextInt();

        // System.out.println("DP Answer = " + dPartition(a));
        System.out.println("Answer = " + partition(a,a));

        sc.close();
    }
}