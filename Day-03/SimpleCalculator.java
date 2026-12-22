
import java.util.Scanner;
public class SimpleCalculator {
    public static void main(String[] args)
    {
        Scanner op = new Scanner(System.in);

        System.out.println("Enter First Number: ");
        double a = op.nextDouble();

        System.out.println("Enter Second Number: ");
        double b = op.nextDouble();

        System.out.println("Enter Operator (+, -, *, /, %): ");
        char ch = op.next().charAt(0);  //to get the character

        switch (ch)
        {
            case '+':
            {
               System.out.println("Addition is: " +(a + b));
               break;
            }

            case '-':
            {
                System.out.println("Substraction is: " +(a - b));
                break;
            }

            case'*':
            {
                System.out.println("Multiplication is: " +(a * b));
                break;
            }

            case '/':
            {
                if(b!=0)
                {
                    System.out.println("Division is: " +(a / b));
                }
                else
                {
                    System.out.println("Cannot divide by zero ");
                }
            }

            case '%':
            {
                    if (b != 0)
                    {
                        System.out.println("Result: " + (a % b));
                    }
                    else
                    {
                        System.out.println("Cannot calculate remainder by zero");
                    }
                    break;
            }


        } //switch
        op.close();
    }//main
} //class
