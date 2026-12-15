
import java.util.*;

public class MaxSumThree {
    public static void main(String[] args) {

        int[] arr = {1, 2, 1, 2, 6, 7, 5, 1};
        int k = 2;

        int n = arr.length;
        int m = n - k + 1;

        long[] sums = new long[m];

        long window = 0;

        for (int i = 0; i < n; i++) {

            window += arr[i];

            if (i >= k) {
                window -= arr[i - k];
            }

            if (i >= k - 1) {
                sums[i - k + 1] = window;
            }
        }

        int[] left = new int[m];
        int[] right = new int[m];

        int best = 0;

        for (int i = 0; i < m; i++) {

            if (sums[i] > sums[best]) {
                best = i;
            }

            left[i] = best;
        }

        best = m - 1;

        for (int i = m - 1; i >= 0; i--) {

            if (sums[i] >= sums[best]) {
                best = i;
            }

            right[i] = best;
        }

        long maxSum = Long.MIN_VALUE;
        int a = 0, b = 0, c = 0;

        for (int mid = k; mid <= m - k - 1; mid++) {

            int first = left[mid - k];
            int third = right[mid + k];

            long total = sums[first] +
                         sums[mid] +
                         sums[third];

            if (total > maxSum) {
                maxSum = total;

                a = first;
                b = mid;
                c = third;
            }
        }

        System.out.println("Maximum Sum: " + maxSum);

        System.out.println("Starting Indices: " +
                           a + ", " + b + ", " + c);
    }
}
