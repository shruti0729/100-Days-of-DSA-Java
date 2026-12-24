import java.util.Scanner;

public class DigitAnalyzer {

    public static void analyzeDigits(int num) {

        if (num < 0) {
            System.out.println("Invalid Number");
            return;
        }

        int original = num;

        int count = 0;
        int sum = 0;
        int evenCount = 0;
        int oddCount = 0;

        int largest = 0;
        int smallest = 9;

        long reverse = 0;

        if (num == 0) {
            count = 1;
            evenCount = 1;
            smallest = 0;
        }

        while (num != 0) {

            int digit = num % 10;

            count++;
            sum += digit;

            if (digit % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }

            if (digit > largest) {
                largest = digit;
            }

            if (digit < smallest) {
                smallest = digit;
            }

            reverse = reverse * 10 + digit;

            num = num / 10;
        }

        System.out.println("Total digits: " + count);
        System.out.println("Sum of digits: " + sum);
        System.out.println("Even digits: " + evenCount);
        System.out.println("Odd digits: " + oddCount);
        System.out.println("Largest digit: " + largest);
        System.out.println("Smallest digit: " + smallest);
        System.out.println("Reverse number: " + reverse);

        if (original == reverse) {
            System.out.println("Palindrome: Yes");
        } else {
            System.out.println("Palindrome: No");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        analyzeDigits(num);

        sc.close();
    }
}