public class MaximunSumOfSubarray {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3 };
        int maxsum = Integer.MIN_VALUE;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                    sum = sum + arr[k];

                }
                if (sum > maxsum) {
                    maxsum = sum;

                }
                System.out.println("sum =" + sum);

            }

        }
        System.out.println("Maximun Sum =" + maxsum);
    }
}
