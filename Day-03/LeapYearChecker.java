//Problem statement: Write a Java program to check whether a given year is a leap year or not.
//Leap year rules (Write in notebook)
//- A year divisible by 400 is a leap year.
//- A year divisible by 100 but not by 400 is not a leap year.
//- A year divisible by 4 but not by 100 is a leap year.
//- All other years are not leap years.

import java.util.Scanner;
import java.util.SortedMap;

public class LeapYearChecker {

    public String CheckIsLeapYear(int year)
    {
        if(year<=0)
        {
            return "Invalid";
        }

        if (year % 400==0 || (year % 100 != 0 && year % 4 == 0 ))
        {
            //System.out.println("Leap Year");
            return "YES";
        }
        else {
            return "No";
        }

    }
//    public static void main(String[] args)
//    {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Enter Year: ");
//        int year = sc.nextInt();
//        LeapYearChecker obj = new LeapYearChecker();
//        String answer = obj.CheckIsLeapYear(year);
//        System.out.println(answer);
//    }
}