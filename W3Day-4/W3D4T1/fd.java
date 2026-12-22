public class MaximumSum {
    public static void main(String[] args) {

        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;

        int sum = 0;

        // Calculate first window sum
        for (int i = 0; i < k; i++) {
            sum = sum + arr[i];
        }

        int max = sum;

        // Slide the window
        for (int i = k; i < arr.length; i++) {

            sum = sum + arr[i] - arr[i-k];

            if (sum > max) {
                max = sum;
            }
        }

        System.out.println(max);
    }
}