
import java.util.*;

public class SubarrayPatterns {
    public static void main(String[] args) {
        int[] a = {2, 4, 3, 5, 6, 7, 2, 4};
        int n = a.length;

        // 1. Maximum average subarray
        double maxAvg = Double.NEGATIVE_INFINITY;
        int maxStart = 0, maxEnd = 0;

        for (int i = 0; i < n; i++) {
            long sum = 0;
            for (int j = i; j < n; j++) {
                sum += a[j];
                double avg = (double) sum / (j - i + 1);
                if (avg > maxAvg) {
                    maxAvg = avg;
                    maxStart = i;
                    maxEnd = j;
                }
            }
        }
        System.out.println("1. Maximum Average: " + maxAvg);
        System.out.print("Subarray: ");
        for (int i = maxStart; i <= maxEnd; i++)
            System.out.print(a[i] + " ");

        // 2. Minimum average subarray
        double minAvg = Double.POSITIVE_INFINITY;
        int minStart = 0, minEnd = 0;

        for (int i = 0; i < n; i++) {
            long sum = 0;
            for (int j = i; j < n; j++) {
                sum += a[j];
                double avg = (double) sum / (j - i + 1);
                if (avg < minAvg) {
                    minAvg = avg;
                    minStart = i;
                    minEnd = j;
                }
            }
        }
        System.out.println("\n2. Minimum Average: " + minAvg);
        System.out.print("Subarray: ");
        for (int i = minStart; i <= minEnd; i++)
            System.out.print(a[i] + " ");

        // 3. Count subarrays containing only even numbers
        long even = 0;
        long count = 0;
        for (int x : a) {
            if (x % 2 == 0) {
                count++;
                even += count;
            } else count = 0;
        }
        System.out.println("\n3. Even Subarrays: " + even);

        // 4. Count subarrays containing only odd numbers
        long odd = 0;
        count = 0;
        for (int x : a) {
            if (x % 2 != 0) {
                count++;
                odd += count;
            } else count = 0;
        }
        System.out.println("4. Odd Subarrays: " + odd);

        // 5. Longest alternating even and odd subarray
        int longest = 1, len = 1;
        for (int i = 1; i < n; i++) {
            if (a[i] % 2 != a[i - 1] % 2)
                len++;
            else
                len = 1;
            longest = Math.max(longest, len);
        }
        System.out.println("5. Longest Alternating Length: " + longest);

        // 6. Shortest subarray containing all distinct elements
        HashSet<Integer> distinct = new HashSet<>();
        for (int x : a) distinct.add(x);

        HashMap<Integer, Integer> map = new HashMap<>();
        int left = 0, minLen = n + 1;
        int start = -1, end = -1;

        for (int right = 0; right < n; right++) {
            map.put(a[right], map.getOrDefault(a[right], 0) + 1);

            while (map.size() == distinct.size()) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                    end = right;
                }

                map.put(a[left], map.get(a[left]) - 1);
                if (map.get(a[left]) == 0)
                    map.remove(a[left]);
                left++;
            }
        }

        System.out.print("6. Shortest Subarray: ");
        for (int i = start; i <= end; i++)
            System.out.print(a[i] + " ");
        System.out.println("\nLength: " + minLen);

        // 7. Subarray with maximum distinct elements
        int maxDistinct = 0, s = 0, e = 0;

        for (int i = 0; i < n; i++) {
            HashSet<Integer> set = new HashSet<>();
            for (int j = i; j < n; j++) {
                set.add(a[j]);
                if (set.size() > maxDistinct) {
                    maxDistinct = set.size();
                    s = i;
                    e = j;
                }
            }
        }

        System.out.print("7. Maximum Distinct Subarray: ");
        for (int i = s; i <= e; i++)
            System.out.print(a[i] + " ");
        System.out.println("\nDistinct Elements: " + maxDistinct);

        // 8. Subarrays with equal first and last elements
        System.out.println("8. Equal First and Last Elements:");
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                if (a[i] == a[j]) {
                    for (int k = i; k <= j; k++)
                        System.out.print(a[k] + " ");
                    System.out.println();
                }
            }
        }
    }
}
