public class TypeCasting {
    public static void main(String[] args)
    {
        //widening conversion(small data type to big data type)
        int a = 100 ;
        double b = a ;

        System.out.println("Integer: " +a);
        System.out.println("Converted double: " +b);

        //Narrowing Conversion(Big data type to small data type conversion)
        double x = 56.25;
        int y = (int) x ;

        System.out.println("Double: " +x);
        System.out.println("Converted Integer: " +y);

        //Character to Integer
        char ch = 'S';
        int value = ch;

        System.out.println("Character: " +ch);
        System.out.println("Numeric value: " +value);

    }


}
//Time Complexity: O(1)
//Space Complexity: O(1)