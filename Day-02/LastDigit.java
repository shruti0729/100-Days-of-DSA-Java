import java.util.Scanner;

public class LastDigit {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int lastDigit = num % 10;

        System.out.println("Last Digit: " + lastDigit);

        sc.close();
    }
}
//Time Complexity: O(1)
//Space Complexity: O(1)