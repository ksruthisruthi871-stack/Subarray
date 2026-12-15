
public class Maxx {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, -10, 4, 5};
        int k = 2;

        int n = arr.length;
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }

        long minPrefix = 0;
        long maxSum = Long.MIN_VALUE;

        for (int i = k; i <= n; i++) {

            minPrefix = Math.min(
                minPrefix, prefix[i - k]
            );

            maxSum = Math.max(
                maxSum, prefix[i] - minPrefix
            );
        }

        System.out.println("Maximum Sum: " + maxSum);
    }
}
