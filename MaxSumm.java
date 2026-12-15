
import java.util.*;

public class MaxSumm {
    public static void main(String[] args) {

        int[] arr = {2, -1, 3, 4, -2};
        int k = 3;

        int n = arr.length;
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }

        Deque<Integer> dq = new ArrayDeque<>();

        long maxSum = Long.MIN_VALUE;

        for (int i = 1; i <= n; i++) {

            while (!dq.isEmpty() && dq.peekFirst() < i - k) {
                dq.pollFirst();
            }

            while (!dq.isEmpty() &&
                   prefix[dq.peekLast()] >= prefix[i - 1]) {
                dq.pollLast();
            }

            dq.addLast(i - 1);

            maxSum = Math.max(
                maxSum, prefix[i] - prefix[dq.peekFirst()]
            );
        }

        System.out.println("Maximum Sum: " + maxSum);
    }
}
