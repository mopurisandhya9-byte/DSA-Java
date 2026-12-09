public class ProductOptimized {
    public static void main(String[] args) {

        int[] arr = { 1, 2, 3, 4 };

        int n = arr.length;

        long[] result = new long[n];

        long prefix = 1;

        // Calculate prefix products
        for (int i = 0; i < n; i++) {

            result[i] = prefix;

            prefix = prefix * arr[i];
        }

        long suffix = 1;

        // Calculate suffix products
        for (int i = n - 1; i >= 0; i--) {

            result[i] = result[i] * suffix;

            suffix = suffix * arr[i];
        }

        for (long num : result) {
            System.out.print(num + " ");
        }
    }
}