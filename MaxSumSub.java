
public class MaxSumSub {
    public static void main(String[] args) {

        int[] arr = {4, -2, 3, -1, 5};

        long current = arr[0];
        long maxSum = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if ((arr[i] > 0 && arr[i - 1] < 0) ||
                (arr[i] < 0 && arr[i - 1] > 0)) {

                current += arr[i];

            } else {
                current = arr[i];
            }

            maxSum = Math.max(maxSum, current);
        }

        System.out.println("Maximum Sum: " + maxSum);
    }
}
