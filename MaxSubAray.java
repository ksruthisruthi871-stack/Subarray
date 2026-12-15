
public class MaxSubAray {
    public static void main(String[] args) {

        int[] arr = {1, -2, 3, -4, 5};

        long noReplace = arr[0];
        long oneReplace = Long.MIN_VALUE;

        long maxSum = arr[0];

        for (int i = 1; i < arr.length; i++) {

            int x = arr[i];

            long previousNo = noReplace;
            long previousOne = oneReplace;

            noReplace = Math.max(x, previousNo + x);

            oneReplace = previousOne == Long.MIN_VALUE
                    ? Long.MIN_VALUE
                    : previousOne + x;

            if (x < 0) {
                oneReplace = Math.max(
                    oneReplace, Math.max(0, previousNo)
                );
            }

            maxSum = Math.max(maxSum, noReplace);
            maxSum = Math.max(maxSum, oneReplace);
        }

        System.out.println("Maximum Sum: " + maxSum);
    }
}
