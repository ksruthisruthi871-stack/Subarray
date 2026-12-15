
import java.util.*;

public class Counttt {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4};

        Map<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int num : arr) {

            if (num % 2 == 0) {
                prefixSum++;
            } else {
                prefixSum--;
            }

            count += map.getOrDefault(prefixSum, 0);

            map.put(prefixSum,
                map.getOrDefault(prefixSum, 0) + 1);
        }

        System.out.println("Count: " + count);
    }
}
