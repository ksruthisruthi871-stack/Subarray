
import java.util.*;

public class MaxNum {
    public static void main(String[] args) {

        int[] arr = {1, 2, 1, 3, 4, 2, 3};
        int k = 4;

        Map<Integer, Integer> map = new HashMap<>();

        int maxDistinct = 0;
        int bestStart = 0;

        for (int i = 0; i < arr.length; i++) {

            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);

            if (i >= k) {
                int old = arr[i - k];

                map.put(old, map.get(old) - 1);

                if (map.get(old) == 0) {
                    map.remove(old);
                }
            }

            if (i >= k - 1) {

                if (map.size() > maxDistinct) {
                    maxDistinct = map.size();
                    bestStart = i - k + 1;
                }
            }
        }

        System.out.println("Maximum Distinct: " + maxDistinct);

        System.out.print("Window: ");

        for (int i = bestStart; i < bestStart + k; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
