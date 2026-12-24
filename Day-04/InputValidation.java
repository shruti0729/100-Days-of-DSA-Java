import java .util.Scanner;
public class InputValidation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num;
        do {
            System.out.println("Enter a number: ");
            num = sc.nextInt();


            if (num <= 0) {
                System.out.println("Invalid number ");
            }
        }
        while (num<=0);
        {
            System.out.println("valid number: " + num);
        }
        sc.close();



    }
}









