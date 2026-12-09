public class LongestConsecutiveBrute {
    public static void main(String[] args) {

        int[] arr = {100, 4, 200, 1, 3, 2, 5};

        int maxLength = 0;
        int start = 0;

        for (int i = 0; i < arr.length; i++) {

            int count = 1;
            int current = arr[i];

            while (true) {
                boolean found = false;

                for (int j = 0; j < arr.length; j++) {
                    if (arr[j] == current + 1) {
                        current++;
                        count++;
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    break;
                }
            }

            if (count > maxLength) {
                maxLength = count;
                start = current - count + 1;
            }
        }

        System.out.print("Longest Consecutive Sequence: ");

        for (int i = 0; i < maxLength; i++) {
            System.out.print((start + i) + " ");
        }

        System.out.println("\nLength: " + maxLength);
    }
}