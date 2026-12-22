import java.util.Scanner;

public class TriangleValidity {
    public static boolean checkValidateTriangle(int a , int b ,int c)
    {
     if ((a > 0 && b > 0 && c > 0 )&&(a + b > c) && (b + c > a) &&(c + a >b))
     {
         return true;
     }
     else
     {
         return false;
     }

    }

    public static void main(String[] arg)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a: ");
        int a = sc.nextInt();

        System.out.println("Enter b: ");
        int b = sc.nextInt();

        System.out.println("Enter c: ");
        int c = sc.nextInt();

        boolean result = checkValidateTriangle(a, b, c);

        if(result)
        {
            System.out.println("Valid Triangle");
        }
        else
        {
            System.out.println("Invalid Triangle");
        }

        sc.close();


    }

}
