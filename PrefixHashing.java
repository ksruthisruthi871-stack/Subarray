
import java.util.*;

public class PrefixHashing {

    // 1. Count subarrays with sum K
    static int countSumK(int[] a, int k) {
        HashMap<Long, Integer> map = new HashMap<>();
        map.put(0L, 1);
        long sum = 0;
        int count = 0;

        for (int x : a) {
            sum += x;
            count += map.getOrDefault(sum - k, 0);
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        return count;
    }

    // 2. Check zero-sum subarray
    static boolean zeroSum(int[] a) {
        HashSet<Long> set = new HashSet<>();
        set.add(0L);
        long sum = 0;

        for (int x : a) {
            sum += x;
            if (set.contains(sum)) return true;
            set.add(sum);
        }
        return false;
    }

    // 3. Longest subarray with sum K
    static int longestSumK(int[] a, int k) {
        HashMap<Long, Integer> map = new HashMap<>();
        map.put(0L, -1);
        long sum = 0;
        int max = 0;

        for (int i = 0; i < a.length; i++) {
            sum += a[i];

            if (map.containsKey(sum - k))
                max = Math.max(max, i - map.get(sum - k));

            map.putIfAbsent(sum, i);
        }
        return max;
    }

    // 4. Count subarrays divisible by K (K != 0)
    static int divisibleK(int[] a, int k) {
        if (k == 0)
            throw new IllegalArgumentException("K cannot be zero");

        HashMap<Long, Integer> map = new HashMap<>();
        map.put(0L, 1);
        long sum = 0;
        int count = 0;

        for (int x : a) {
            sum += x;
            long rem = Math.floorMod(sum, (long) k);

            count += map.getOrDefault(rem, 0);
            map.put(rem, map.getOrDefault(rem, 0) + 1);
        }
        return count;
    }

    // 5. Longest subarray with equal zeros and ones
    static int equalZeroOne(int[] a) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int sum = 0, max = 0;

        for (int i = 0; i < a.length; i++) {
            sum += (a[i] == 0) ? -1 : 1;

            if (map.containsKey(sum))
                max = Math.max(max, i - map.get(sum));
            else
                map.put(sum, i);
        }
        return max;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, -2, 2};
        int k = 3;

        System.out.println("1. Count Sum K: " + countSumK(a, k));

        int[] b = {4, 2, -3, 1, 6};
        System.out.println("2. Zero Sum: " + zeroSum(b));

        System.out.println("3. Longest Sum K: " + longestSumK(a, k));

        int[] c = {4, 5, 0, -2, -3, 1};
        System.out.println("4. Divisible by K: " + divisibleK(c, 5));

        int[] d = {0, 0, 1, 0, 1, 1, 0};
        System.out.println("5. Equal Zeros and Ones: " + equalZeroOne(d));
    }
}
