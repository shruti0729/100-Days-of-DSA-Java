import java.util.ArrayList;

public class ArrayListBasics {
    public static void main(String[] args) {

        // Create an ArrayList
        ArrayList<Integer> numbers = new ArrayList<>();

        // Add elements
        numbers.add(100);
        numbers.add(200);
        numbers.add(300);
        numbers.add(400);
        numbers.add(500);

        // Display original list
        System.out.println("Original list: " + numbers);
        System.out.println("Original size: " + numbers.size());

        // Access third element
        System.out.println("Third element: " + numbers.get(2));

        // Update second element
        numbers.set(1, 250);
        System.out.println("Updated list: " + numbers);

        // Remove fourth element
        numbers.remove(3);

        System.out.println("Final list: " + numbers);
        System.out.println("Final size: " + numbers.size());

        // Search and check whether list is empty
        System.out.println("Contains 300: " + numbers.contains(300));
        System.out.println("Is empty: " + numbers.isEmpty());
    }
}