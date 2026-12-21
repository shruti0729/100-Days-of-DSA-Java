public class DataTypes {
    public static void main(String[] args) {

        // Primitive data types
        byte a = 100;
        short b = 20000;
        int c = 50000;
        long d = 9876543210L;
        float e = 85.5f;
        double f = 99.99;
        char g = 'A';
        boolean h = true;

        // Non-primitive data types
        String name = "Shruti";
        int[] numbers = {10, 20, 30};

        // Display values
        System.out.println("Byte: " + a);
        System.out.println("Short: " + b);
        System.out.println("Integer: " + c);
        System.out.println("Long: " + d);
        System.out.println("Float: " + e);
        System.out.println("Double: " + f);
        System.out.println("Character: " + g);
        System.out.println("Boolean: " + h);
        System.out.println("String: " + name);
        System.out.println("First array element: " + numbers[0]);
    }
}
//Time Complexity: O(1)
//Space Complexity: O(1) for this fixed-size example.