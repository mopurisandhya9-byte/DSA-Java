class MaxSubarraySumCircular {
    public static void main(String[] args) {

        int[] arr = { 5, -3, 5 };
        int n = arr.length;

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            public class Circular {
                public static void main(String[] args) {

                    int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };

                    int totalSum = 0;

                    int currentMax = arr[0];
                    int maxSum = arr[0];

                    int currentMin = arr[0];
                    int minSum = arr[0];

                    for (int i = 0; i < arr.length; i++) {

                        totalSum += arr[i];

                        if (i > 0) {
                            currentMax = Math.max(arr[i], currentMax + arr[i]);
                            maxSum = Math.max(maxSum, currentMax);

                            currentMin = Math.min(arr[i], currentMin + arr[i]);
                            minSum = Math.min(minSum, currentMin);
                        }
                    }

                    // If all elements are negative
                    if (maxSum < 0) {
                        System.out.println("Maximum Circular Subarray Sum = " + maxSum);
                    } else {
                        int circularSum = totalSum - minSum;

                        int answer = Math.max(maxSum, circularSum);

                        System.out.println("Maximum Circular Subarray Sum = " + answer);
                    }
                }
            }

            int sum = 0;

            for (int j = 0; j < n; j++) {

                int index = (i + j) % n;

                sum = sum + arr[index];

                System.out.println("Element = " + arr[index]
                        + " Sum = " + sum);

                if (sum > maxSum) {
                    maxSum = sum;
                }
            }
        }

        System.out.println("Maximum Circular Subarray Sum = " + maxSum);
    }
}
