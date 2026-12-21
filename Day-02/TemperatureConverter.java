import java.util.Scanner;
public class TemperatureConverter {
    public static void main(String[] args)
    {
        Scanner sc =new Scanner(System.in);

        System.out.println("Enter temperature in Celsius: ");
        double celsius = sc.nextDouble();

        double fahrenheit = ((celsius * 9.0 / 5.0) + 32 );

        System.out.println("Fahrenheit: " +fahrenheit);

        sc.close();


    }
}
//Time Complexity: O(1)
//Space Complexity: O(1)
