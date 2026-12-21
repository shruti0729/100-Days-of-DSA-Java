import java.util.Scanner;
public class MaximumOfThree {

    public static void main(String[] arg)
    {
         Scanner sc = new Scanner(System.in);

        System.out.println("Enter First Number: ");
        int num1 = sc.nextInt();

        System.out.println("Enter First Number: ");
        int num2 = sc.nextInt();

        System.out.println("Enter First Number: ");
        int num3 = sc.nextInt();

        int max = ((num1>=num2 && num1>=num3)? num1 :
                ((num2>=num3) ? num2 : num3)) ;

        System.out.println("Maximum: " +max);

        sc.close();

    }

}
