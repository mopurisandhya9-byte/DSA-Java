public class SlidingWindowBrute {
    public static void main(String[] args) {

        int[] arr = { 10, 20, 15, 30, 25, 40, 35 };

        int k = 3;
        int n = arr.length;

        for (int i = 0; i <= n - k; i++) {

            int max = arr[i];

            for (int j = i; j < i + k; j++) {

                if (arr[j] > max) {
                    max = arr[j];
                }
            }

            System.out.print(max + " ");
        }
    }
}