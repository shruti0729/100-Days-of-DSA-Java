import java.util.Scanner;
public class SwapNumbers {

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a : ");
        int a = sc.nextInt();

        System.out.println("Enter b: ");
        int b = sc.nextInt();

        System.out.println("a = " +a);
        System.out.println("b = " +b);

        a = a + b;//ex. 5 = 5+2(7)
        b = a - b;//ex. 2 = 5-2(3)
        a = a - b;//ex. 7 = 7-3 (5)

        System.out.println("After Swapping: ");
        System.out.println("a = " +a);
        System.out.println("b = " +b);

        sc.close();

    }
}
//Time Complexity	O(1)
//Auxiliary Space Complexity	O(1)