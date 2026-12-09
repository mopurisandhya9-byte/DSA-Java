import java.util.ArrayDeque;
import java.util.Deque;

public class SlidingWindowOptimized {
    public static void main(String[] args) {

        int[] arr = { 10, 20, 15, 30, 25, 40, 35 };

        int k = 3;
        int n = arr.length;

        Deque<Integer> dq = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {

            // Remove expired indices
            while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            // Remove smaller elements
            while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[i]) {
                dq.pollLast();
            }

            dq.addLast(i);

            // Print maximum after first window
            if (i >= k - 1) {
                System.out.print(arr[dq.peekFirst()] + " ");
            }
        }
    }
}