public class SubarrayPrograms {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3};
        int n = arr.length;

        // 1. Print all subarrays
        System.out.println("1. All Subarrays:");
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }
                System.out.println();
            }
        }

        // 2. Count total subarrays
        int count = n * (n + 1) / 2;
        System.out.println("\n2. Total Subarrays: " + count);

        // 3. Print subarrays with indices
        System.out.println("\n3. Subarrays with Indices:");
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                System.out.print(i + " to " + j + " : ");
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }
                System.out.println();
            }
        }

        // 4. Sum of every subarray
        System.out.println("\n4. Sum of Every Subarray:");
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += arr[j];
                System.out.println(sum);
            }
        }

        // 5. Maximum subarray sum using three loops
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int sum = 0;
                for (int k = i; k <= j; k++) {
                    sum += arr[k];
                }
                if (sum > max) {
                    max = sum;
                }
            }
        }
        System.out.println("\n5. Maximum Sum: " + max);

        // 6. Minimum subarray sum
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += arr[j];
                if (sum < min) {
                    min = sum;
                }
            }
        }
        System.out.println("\n6. Minimum Sum: " + min);

        // 7. Smallest length subarray with sum > target
        int target = 3;
        int minLength = Integer.MAX_VALUE;
        int start = -1, end = -1;

        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += arr[j];

                if (sum > target && j - i + 1 < minLength) {
                    minLength = j - i + 1;
                    start = i;
                    end = j;
                }
            }
        }

        System.out.println("\n7. Smallest Length Subarray:");
        if (start == -1) {
            System.out.println("No subarray found");
        } else {
            for (int i = start; i <= end; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println("\nLength: " + minLength);
        }

        // 8. Print subarrays whose sum is even
        System.out.println("\n8. Even Sum Subarrays:");
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += arr[j];

                if (sum % 2 == 0) {
                    for (int k = i; k <= j; k++) {
                        System.out.print(arr[k] + " ");
                    }
                    System.out.println(" Sum: " + sum);
                }
            }
        }
    }
}
