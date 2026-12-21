public class SmallestNumber {
    public static void main(String[] args) {

        int a = 85;
        int b = 45;

        // Compare both numbers
        if (a < b) {
            System.out.println("Smallest number: " + a);
        } else if (b < a) {
            System.out.println("Smallest number: " + b);
        } else {
            System.out.println("Both numbers are equal.");
        }
    }
}