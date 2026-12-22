//Problem statement: Write a Java program to accept marks from the user and display the corresponding grade
// using an else-if ladder.
//Grading criteria
//Marks  	Grade
//90–100	A+
//80–89 	A
//70–79 	B
//60–69	    C
//40–59 	D
//0–39	   Fail
//Below 0 or above 100	Invalid marks
import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args)
    {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Marks: ");
        int marks = sc.nextInt();

        if(marks>=90 && marks<=100)
        {
            System.out.println("A+ Grade");
        }
        else if (marks>=80 && marks<=89)
        {
            System.out.println("A Grade ");
        }
        else if (marks>=70 && marks<=79)
        {
            System.out.println("B Grade ");
        }
        else if (marks>=60 && marks<=69)
        {
            System.out.println("C Grade ");
        }
        else if (marks>=40 && marks<=59)
        {
            System.out.println("D Grade ");
        }
        else if (marks>=0 && marks<=39)
        {
            System.out.println("Fail ");
        }
        else
        {
            System.out.println("Invalid Marks");
        }

       sc.close();
    }
}
