import java.util.Objects;
import java.util.Scanner;

public class CheckAllLeapYear {
    public void printAllLeapYear(int year_1, int year_2)
    {

        LeapYearChecker obj = new LeapYearChecker();//called the method which is already exist

        for (int i = year_1; i <= year_2; i++) {
            String answer = obj.CheckIsLeapYear(i); //called from already existing function

//            1980 = Is a Leap year
//            1980 = Is Not a Leap year
//            1980 = Is Invalid Value for year

            String op = "";
            if (Objects.equals(answer, "YES")) {
                op = " = Is a Leap year";
            } else if (Objects.equals(answer, "No")) {
                op = " = Is not a Leap year";
            } else if (Objects.equals(answer, "INVALID")) {
                op = " = Is Invalid Value for year";
            }

            System.out.println(i + op);

        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first Year: ");
        int year_1 = sc.nextInt();

        System.out.print("Enter second Year: ");
        int year_2 = sc.nextInt();

        CheckAllLeapYear obj = new CheckAllLeapYear();
        obj.printAllLeapYear(year_1, year_2);


    }
}
