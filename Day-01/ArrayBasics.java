public class ArrayBasics {
    public static void main(String[] args) {

        // Initialize an integer array
        int[] numbers = {15, 25, 35, 45, 55, 65};

        System.out.println("Array length: " + numbers.length);

        // Check whether the array is empty
        if (numbers.length > 0) {

            int firstElement = numbers[0];
            int lastElement = numbers[numbers.length - 1];

            System.out.println("First element: " + firstElement);
            System.out.println("Last element: " + lastElement);

        } else {
            System.out.println("The array is empty; no elements to display.");
        }
    }
}