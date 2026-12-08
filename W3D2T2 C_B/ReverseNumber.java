public class ReverseNumber {
    public static void main(String[] args) {
        int n = 123;
        int Reverse = 0;

        while (n > 0) {
            int digit = n % 10;
            Reverse = Reverse * 10 + digit;
            n = n / 10;

        }
        System.out.println(Reverse);

    }
}
