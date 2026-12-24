import java.util.Scanner;

public class EvenOddDigits {

    public static void checkEvenOddDigits(int num)
    {
        int evenCount = 0;
        int oddCount = 0;

        if(num==0)
        {
            evenCount=1;
        }

        while (num != 0) {
            int digit = num % 10;

            if (num%2==0)
            {
                evenCount++;
            }
            else
            {
                oddCount++;
            }
            num = num /10 ;

        }

        System.out.println("Even Count: " +evenCount);
        System.out.println("Odd Count: " +oddCount);


    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int a = sc.nextInt();

        checkEvenOddDigits(a);

    }
}
