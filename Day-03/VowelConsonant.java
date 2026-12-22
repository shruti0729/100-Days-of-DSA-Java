//Problem statement: Write a Java program to accept a character from the user and check whether it is a vowel or consonant.

import java.util.Scanner;
public class VowelConsonant {

    public static String checkVowelConsonant(char ch)
    {

        ch = Character.toLowerCase(ch);

        if(ch <'a' || ch > 'z')
        {
           return "Invalid Character";
        }

        else if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
        {
            return "Vowel";
        }

        else
        {
            return "Consonant";
        }

    }
    public static void main(String[]srgs)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Character: ");
        char ch = sc.next().charAt(0);

        String result = checkVowelConsonant(ch);

        System.out.println(result);

    }
}
