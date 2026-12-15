
public class SubarrayLogic {
    public static void main(String[] args) {
        int[] arr = {1, -2, 3, 4, -1, -2, 5, -3};
        int n = arr.length;
        int k = 3;

        // 1. Maximum subarray sum using two loops
        long max = Long.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            long sum = 0;
            for (int j = i; j < n; j++) {
                sum += arr[j];
                if (sum > max) max = sum;
            }
        }
        System.out.println("1. Maximum Sum: " + max);

        // 2. Minimum subarray sum using two loops
        long min = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            long sum = 0;
            for (int j = i; j < n; j++) {
                sum += arr[j];
                if (sum < min) min = sum;
            }
        }
        System.out.println("2. Minimum Sum: " + min);

        // 3 and 4. Count positive and negative sum subarrays
        int positive = 0, negative = 0;
        for (int i = 0; i < n; i++) {
            long sum = 0;
            for (int j = i; j < n; j++) {
                sum += arr[j];
                if (sum > 0) positive++;
                else if (sum < 0) negative++;
            }
        }
        System.out.println("3. Positive Sum Subarrays: " + positive);
        System.out.println("4. Negative Sum Subarrays: " + negative);

        // 5 and 6. Maximum and minimum sum of size K
        long maxK = Long.MIN_VALUE, minK = Long.MAX_VALUE;
        for (int i = 0; i <= n - k; i++) {
            long sum = 0;
            for (int j = i; j < i + k; j++)
                sum += arr[j];
            if (sum > maxK) maxK = sum;
            if (sum < minK) minK = sum;
        }
        System.out.println("5. Maximum K Sum: " + maxK);
        System.out.println("6. Minimum K Sum: " + minK);

        // 7. Maximum sum subarray indices
        max = Long.MIN_VALUE;
        int start = 0, end = 0;
        for (int i = 0; i < n; i++) {
            long sum = 0;
            for (int j = i; j < n; j++) {
                sum += arr[j];
                if (sum > max) {
                    max = sum;
                    start = i;
                    end = j;
                }
            }
        }
        System.out.println("7. Maximum Sum Indices: " + start + " " + end);

        // 8. Longest subarray with positive elements
        int longestPos = 0, count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] > 0) {
                count++;
                longestPos = Math.max(longestPos, count);
            } else count = 0;
        }
        System.out.println("8. Longest Positive Length: " + longestPos);

        // 9. Longest subarray with negative elements
        int longestNeg = 0;
        count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] < 0) {
                count++;
                longestNeg = Math.max(longestNeg, count);
            } else count = 0;
        }
        System.out.println("9. Longest Negative Length: " + longestNeg);
    }
}
