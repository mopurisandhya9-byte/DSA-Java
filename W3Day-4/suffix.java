
class suffix {
    public static void main(String[] args) {

        int[] arr = { 2, 4, 6, 8, 10 };
        int length = arr.length;

        int[] suffixsum = new int[length];

        suffixsum[length - 1] = arr[length - 1];

        for (int i = length - 2; i >= 0; i--) {
            suffixsum[i] = suffixsum[i + 1] + arr[i];
        }

        for (int i = 0; i < length; i++) {
            System.out.print(suffixsum[i] + " ");
        }
    }
}
