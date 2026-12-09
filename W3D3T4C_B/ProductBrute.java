public class ProductBrute {
    public static void main(String[] args) {

        int[] arr = { 1, 2, 3, 4 };

        int n = arr.length;

        long[] result = new long[n];

        for (int i = 0; i < n; i++) {

            long product = 1;

            for (int j = 0; j < n; j++) {

                if (i != j) {
                    product = product * arr[j];
                }
            }

            result[i] = product;
        }

        for (long num : result) {
            System.out.print(num + " ");
        }
    }
}