public class EvenOdd {
    public static void main(String[] args) {

        int number = 27;

        System.out.println("Number: " + number);

        // Check divisibility by 2
        if (number % 2 == 0) {
            System.out.println("Result: Even");
        } else {
            System.out.println("Result: Odd");
        }
    }
}