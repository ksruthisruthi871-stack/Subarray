
import java.util.*;

public class Xor {
    public static void main(String[] args) {

        int[] arr = {4, 2, 2, 6, 4};
        int k = 6;

        Map<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int prefixXor = 0;
        int count = 0;

        for (int num : arr) {

            prefixXor ^= num;

            int required = prefixXor ^ k;

            count += map.getOrDefault(required, 0);

            map.put(prefixXor,
                map.getOrDefault(prefixXor, 0) + 1);
        }

        System.out.println("Count: " + count);
    }
}
