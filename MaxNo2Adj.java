
public class MaxNo2Adj {
    public static void main(String[] args) {

        int[] arr = {3, 2, 7, 10};

        int include = 0;
        int exclude = 0;

        for (int num : arr) {

            int newInclude = exclude + num;

            int newExclude = Math.max(include, exclude);

            include = newInclude;
            exclude = newExclude;
        }

        int maxSum = Math.max(include, exclude);

        // Allow selecting no elements.
        maxSum = Math.max(0, maxSum);

        System.out.println("Maximum Sum: " + maxSum);
    }
}
