
import java.util.*;

public class SubArray {
    public static void main(String[] args) {

        int[] arr = {1, -2, 3, -4, 5, -6};

        Map<Integer, Integer> map = new HashMap<>();

        map.put(0, -1);

        int prefixSum = 0;
        int maxLength = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > 0) {
                prefixSum++;
            } else if (arr[i] < 0) {
                prefixSum--;
            }

            if (map.containsKey(prefixSum)) {

                int length = i - map.get(prefixSum);

                maxLength = Math.max(maxLength, length);

            } else {

                map.put(prefixSum, i);
            }
        }

        System.out.println("Longest Length: " + maxLength);
    }
}
