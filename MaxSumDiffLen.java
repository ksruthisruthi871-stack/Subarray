
public class MaxSumDiffLen {

    static long maxTwo(int[] arr, int k, int l) {

        int n = arr.length;
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }

        long[] bestK = new long[n + 1];

        long best = Long.MIN_VALUE;

        for (int i = k; i <= n; i++) {

            long sum = prefix[i] - prefix[i - k];

            best = Math.max(best, sum);
            bestK[i] = Math.max(bestK[i - 1], best);
        }

        long answer = Long.MIN_VALUE;

        for (int i = k + l; i <= n; i++) {

            long sumL = prefix[i] - prefix[i - l];

            answer = Math.max(
                answer, bestK[i - l] + sumL
            );
        }

        return answer;
    }

    public static void main(String[] args) {

        int[] arr = {0, 6, 5, 2, 2, 5, 1, 9};

        int k = 1;
        int l = 2;

        long result = Math.max(
            maxTwo(arr, k, l),
            maxTwo(arr, l, k)
        );

        System.out.println("Maximum Sum: " + result);
    }
}
