import java.util.Scanner;

public class NumberRangeAnalyzer {

    public static void analyzeRange(int start, int end) {


        if (start > end) {
            System.out.println("Invalid Range");
            return;
        }

        int evenCount = 0;
        int oddCount = 0;
        int divisibleCount = 0;

        long evenSum = 0;
        long oddSum = 0;

        for (long i = start; i <= end; i++) {

            if (i % 2 == 0) {
                evenCount++;
                evenSum += i;
            } else {
                oddCount++;
                oddSum += i;
            }

            if (i % 3 == 0 && i % 5 == 0) {
                divisibleCount++;
            }
        }

        long totalCount = (long) end - start + 1;
        long totalSum = evenSum + oddSum;

        double average = (double) totalSum / totalCount;

        System.out.println("Even numbers count: " + evenCount);
        System.out.println("Even numbers sum: " + evenSum);

        System.out.println("Odd numbers count: " + oddCount);
        System.out.println("Odd numbers sum: " + oddSum);

        System.out.println("Divisible by 3 and 5: " + divisibleCount);

        System.out.println("Average: " + average);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting number: ");
        int start = sc.nextInt();

        System.out.print("Enter ending number: ");
        int end = sc.nextInt();

        analyzeRange(start, end);

        sc.close();
    }
}