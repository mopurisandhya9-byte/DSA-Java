
public class MissingIDOptimized {

    public static void main(String[] args) {

        int[] arr = { 1, 2, 3, 5, 6, 7 };
        int n = 7;

        long expectedSum = (long) n * (n + 1) / 2;

        long actualSum = 0;

        for (int i = 0; i < arr.length; i++) {
            actualSum = actualSum + arr[i];
        }

        long missing = expectedSum - actualSum;

        System.out.println("Missing ID: " + missing);
    }
}
