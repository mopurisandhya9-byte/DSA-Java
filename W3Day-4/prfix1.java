
public class prfix1 {
    public static void main(String[] args) {

        int[] arr = { 1, 1, 1, 1, 5, 2, 2 };

        int len = arr.length;

        int[] prefix = new int[len];
        int[] suffix = new int[len];

        // Prefix Sum
        prefix[0] = arr[0];

        for (int i = 1; i < len; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        // Suffix Sum
        suffix[len - 1] = arr[len - 1];

        for (int i = len - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + arr[i];
        }

        // Find Equilibrium Index
        for (int i = 1; i < len - 1; i++) {

            int leftsum = prefix[i - 1];
            int rightsum = suffix[i + 1];

            if (leftsum == rightsum) {
                System.out.println("Index: " + i);
                break;
            }
        }
    }
}
