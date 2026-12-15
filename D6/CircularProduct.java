class CircularProduct {
    public static void main(String[] args) {

        int[] arr = { 5, -3, 5 };
        int n = arr.length;

        int maxProduct = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {

            int product = 1;

            for (int j = 0; j < n; j++) {

                int index = (i + j) % n;

                product = product * arr[index];

                maxProduct = Math.max(maxProduct, product);

            }
        }

        System.out.println("Maximum Circular Subarray Product = " + maxProduct);
    }
}
