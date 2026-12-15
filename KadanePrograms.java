
public class KadanePrograms {

    // 1. Maximum subarray sum
    static long maxSum(int[] a) {
        long curr = a[0], max = a[0];
        for (int i = 1; i < a.length; i++) {
            curr = Math.max(a[i], curr + a[i]);
            max = Math.max(max, curr);
        }
        return max;
    }

    // 2. Minimum subarray sum
    static long minSum(int[] a) {
        long curr = a[0], min = a[0];
        for (int i = 1; i < a.length; i++) {
            curr = Math.min(a[i], curr + a[i]);
            min = Math.min(min, curr);
        }
        return min;
    }

    // 3. Maximum sum when all elements are negative
    static long allNegative(int[] a) {
        return maxSum(a);
    }

    // 4. Print maximum sum subarray
    static void printMaxSubarray(int[] a) {
        long curr = a[0], max = a[0];
        int start = 0, end = 0, temp = 0;

        for (int i = 1; i < a.length; i++) {
            if (a[i] > curr + a[i]) {
                curr = a[i];
                temp = i;
            } else {
                curr += a[i];
            }

            if (curr > max) {
                max = curr;
                start = temp;
                end = i;
            }
        }

        System.out.print("Subarray: ");
        for (int i = start; i <= end; i++)
            System.out.print(a[i] + " ");

        System.out.println("\nMaximum Sum: " + max);
    }

    // 5. Maximum circular subarray sum
    static long circularSum(int[] a) {
        long max = maxSum(a);
        if (max < 0) return max;

        long total = 0;
        for (int x : a) total += x;

        return Math.max(max, total - minSum(a));
    }

    // 6. Maximum product subarray
    static long maxProduct(int[] a) {
        long max = a[0], maxEnd = a[0], minEnd = a[0];

        for (int i = 1; i < a.length; i++) {
            long x = a[i];

            if (x < 0) {
                long temp = maxEnd;
                maxEnd = minEnd;
                minEnd = temp;
            }

            maxEnd = Math.max(x, maxEnd * x);
            minEnd = Math.min(x, minEnd * x);
            max = Math.max(max, maxEnd);
        }
        return max;
    }

    // 7. Maximum sum after deleting at most one element
    static long deleteOne(int[] a) {
        long noDelete = a[0];
        long oneDelete = Long.MIN_VALUE;
        long max = a[0];

        for (int i = 1; i < a.length; i++) {
            long nextDelete = Math.max(noDelete,
                oneDelete == Long.MIN_VALUE ?
                Long.MIN_VALUE : oneDelete + a[i]);

            noDelete = Math.max(a[i], noDelete + a[i]);
            oneDelete = nextDelete;

            max = Math.max(max, Math.max(noDelete, oneDelete));
        }
        return max;
    }

    // 8. Maximum sum of two non-overlapping subarrays
    static long twoSubarrays(int[] a) {
        int n = a.length;
        if (n < 2) return Long.MIN_VALUE;

        long[] left = new long[n];
        long[] right = new long[n];

        long curr = a[0];
        left[0] = curr;

        for (int i = 1; i < n; i++) {
            curr = Math.max(a[i], curr + a[i]);
            left[i] = Math.max(left[i - 1], curr);
        }

        curr = a[n - 1];
        right[n - 1] = curr;

        for (int i = n - 2; i >= 0; i--) {
            curr = Math.max(a[i], curr + a[i]);
            right[i] = Math.max(right[i + 1], curr);
        }

        long max = Long.MIN_VALUE;

        for (int i = 0; i < n - 1; i++) {
            max = Math.max(max, left[i] + right[i + 1]);
        }

        return max;
    }

    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        System.out.println("1. Maximum Sum: " + maxSum(arr));
        System.out.println("2. Minimum Sum: " + minSum(arr));

        int[] negative = {-5, -2, -8};
        System.out.println("3. All Negative Maximum: "
                           + allNegative(negative));

        System.out.println("4. Maximum Subarray:");
        printMaxSubarray(arr);

        System.out.println("5. Circular Maximum Sum: "
                           + circularSum(arr));

        System.out.println("6. Maximum Product: "
                           + maxProduct(arr));

        System.out.println("7. Maximum Sum After Deletion: "
                           + deleteOne(arr));

        System.out.println("8. Two Non-overlapping Maximum Sum: "
                           + twoSubarrays(arr));
    }
}
