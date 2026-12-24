//Problem: Write a Java program to calculate the sum of all digits of a given non-negative integer using a while loop.
//
//Input: 1234
//
//Expected output: 10
//Logic building
//Ab hum previous concepts combine karenge:
//1. Last digit extract karo using % 10.
//2. Extracted digit ko sum mein add karo.
//3. Last digit remove karo using / 10.
//4. Number zero hone tak repeat karo.

import java.util.Scanner;
public class SumOfDigits {
    public static int sumOfWholeInteger(int num) {
        int sum = 0;

        while (num != 0)
        {
            int digit = num % 10; //extraction of last digit
            sum += digit;     //addition of extracted digit to sum
            num = num / 10; //removal of last digit
        }
       return sum;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a  Number: ");
        int a = sc.nextInt();

        int result = sumOfWholeInteger(a);

        System.out.println("Sum of digits: " + result);

        sc.close();

    }
}
