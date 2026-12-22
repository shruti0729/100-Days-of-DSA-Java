import javax.xml.transform.Source;
import java.util.Scanner;

public class PositiveNegativeZero {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number: ");
        int num = sc.nextInt();

        //Else- if Ladder implementation

        if(num > 0)
        {
            System.out.println("Positive");
        }
        else if (num < 0 )
        {
            System.out.println("Negative ");
        }
        else
        {
            System.out.println("Zero");
        }

        sc.close();

    }
}
