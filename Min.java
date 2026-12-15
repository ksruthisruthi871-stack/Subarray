
public class Min {
    public static void main(String[] args) {

        int[] arr = {1, 12, -5, -6, 50, 3};
        int k = 4;

        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        int minSum = sum;

        for (int i = k; i < arr.length; i++) {

            sum = sum + arr[i] - arr[i - k];

            minSum = Math.min(minSum, sum);
        }

        double average = (double) minSum / k;

        System.out.println("Minimum Average: " + average);
    }
}
