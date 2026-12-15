class prfix {
    public static void main(String[] args) {
        int[] arr = { 2, 4, 6, 8, 10 };
        int lenth = arr.length;
        int[] prfixsum = new int[lenth];

        prfixsum[0] = arr[0];

        for (int i = 1; i < lenth; i++) {
            prfixsum[i] = prfixsum[i - 1] + arr[i];
        }
        for (int i = 0; i < lenth; i++) {
            System.out.println(prfixsum[i] + " ");
        }

    }
}