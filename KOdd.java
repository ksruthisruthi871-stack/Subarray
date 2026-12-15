
public class KOdd {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 2;

        int left = 0;
        int oddCount = 0;
        int maxLength = 0;

        for (int right = 0; right < arr.length; right++) {

            if (arr[right] % 2 != 0) {
                oddCount++;
            }

            while (oddCount > k) {

                if (arr[left] % 2 != 0) {
                    oddCount--;
                }

                left++;
            }

            maxLength = Math.max(
                maxLength, right - left + 1
            );
        }

        System.out.println("Longest Length: " + maxLength);
    }
}
