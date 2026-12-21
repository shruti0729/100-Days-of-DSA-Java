public class Operators {
    public static void main(String []arg)
    {
        int a = 10 ;
        int b = 3 ;

        //1.Arithmetic Operators
        System.out.println("Addition is: " +(a+b));
        System.out.println("Substraction is: " +(a-b));
        System.out.println("Multiplication is: " +(a*b));
        System.out.println("Division is: " +(a/b));
        System.out.println("Remainder is: " +(a%b));

        System.out.println("\n");

        //2.Relational Operators
        System.out.println("Equal:" +(a==b));
        System.out.println("Not Equal:" +(a!=b));
        System.out.println("Greater Than:" +(a>b));
        System.out.println("Less than:" +(a<b));
        System.out.println("Greater Than Equal:" +(a>=b));
        System.out.println("Less Than Equal:" +(a<=b));

        System.out.println("\n");

        //Logical Operators
        System.out.println("AND Operator: "+(a>5 && b>5));
        System.out.println("OR Operator: "+(a>5 || b>5));

        System.out.println("\n");

        //Assignment Operators
        int x = 10 ;
        x += 5 ;//(x=x+5)

        System.out.println("Updated x: " +x);

        System.out.println("\n");

        //Unary Operators
        //1.Pre-Increment
        int p = 5;
        int q = ++p;

        System.out.println("Pre-increment p: " + p);
        System.out.println("Pre-increment q: " + q);

        //2.Post-Increment
        int m = 5;
        int n = m++;

        System.out.println("Post-increment m: " + m);
        System.out.println("Post-increment n: " + n);

        System.out.println("\n");

        //Ternary operator
        int max = (a > b) ? a : b;
        System.out.println("Maximum: " + max);

        System.out.println("\n");

        // Bitwise operator
        System.out.println("Bitwise AND: " + (a & b));

    }
}
//Time Complexity: O(1)
//Space Complexity: O(1)