import java.util.Scanner;
public class EvenOddInput {
    public static void main(String[] args)
    {
        Scanner sc =new Scanner(System.in);

        System.out.println("Enter Number: ");
        int num = sc.nextInt();

        String result = (num % 2 == 0) ? "Even" : "Odd";

        System.out.println(result);

        sc.close();

    }
}
//Time Complexity: O(1)
//Space Complexity: O(1)
