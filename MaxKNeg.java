
import java.util.*;

public class MaxKNeg {
    public static void main(String[] args) {

        int[] arr = {1, -2, 3, -4, 5};
        int k = 2;

        int n = arr.length;

        long[] dp = new long[k + 1];

        Arrays.fill(dp, Long.MIN_VALUE);

        long maxSum = Long.MIN_VALUE;

        for (int x : arr) {

            long[] next = new long[k + 1];

            Arrays.fill(next, Long.MIN_VALUE);

            for (int j = 0; j <= k; j++) {

                // Keep the current element.
                if (dp[j] != Long.MIN_VALUE) {
                    next[j] = dp[j] + x;
                }

                // Start a new subarray.
                if (j == 0) {
                    next[j] = Math.max(next[j], x);
                }

                // Replace a negative element with zero.
                if (x < 0 && j > 0) {

                    if (dp[j - 1] != Long.MIN_VALUE) {
                        next[j] = Math.max(
                            next[j], dp[j - 1]
                        );
                    }

                    if (j == 1) {
                        next[j] = Math.max(next[j], 0);
                    }
                }
            }

            dp = next;

            for (int j = 0; j <= k; j++) {
                maxSum = Math.max(maxSum, dp[j]);
            }
        }

        System.out.println("Maximum Sum: " + maxSum);
    }
}
