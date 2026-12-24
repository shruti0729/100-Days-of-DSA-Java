public class FirstDivisibleNumber {

    public static void main(String[] args) {

        for (int i = 1; i <= 100; i++) {

            if (i % 7 == 0 && i % 5 == 0) {

                System.out.println("First divisible number: " + i);

                break;
            }
        }
    }
}