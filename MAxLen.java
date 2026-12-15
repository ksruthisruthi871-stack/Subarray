
import java.util.*;

public class MAxLen {
    public static void main(String[] args) {

        int[] arr = {2, 7, 6, 1, 4, 5};
        int k = 3;

        Map<Integer, Integer> map = new HashMap<>();

        map.put(0, -1);

        int prefixSum = 0;
        int maxLength = 0;

        for (int i = 0; i < arr.length; i++) {

            prefixSum += arr[i];

            int remainder = ((prefixSum % k) + k) % k;

            if (map.containsKey(remainder)) {

                int length = i - map.get(remainder);

                maxLength = Math.max(maxLength, length);

            } else {

                map.put(remainder, i);
            }
        }

        System.out.println("Longest Length: " + maxLength);
    }
}
