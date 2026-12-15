
import java.util.*;

public class Longest {
    public static void main(String[] args) {

        int[] arr = {1, 2, 1, 2, 3};
        int k = 2;

        Map<Integer, Integer> map = new HashMap<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < arr.length; right++) {

            map.put(arr[right],
                map.getOrDefault(arr[right], 0) + 1);

            while (map.size() > k) {

                int value = arr[left];

                map.put(value, map.get(value) - 1);

                if (map.get(value) == 0) {
                    map.remove(value);
                }

                left++;
            }

            maxLength = Math.max(maxLength, right - left + 1);
        }

        System.out.println("Longest Length: " + maxLength);
    }
}
