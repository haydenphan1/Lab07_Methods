public class Main
{
    public static void main(String[] args)
    {
        int result = twoNumbers(5, 6, 6);
        System.out.println("The result is " + result);
    }
    // This method requires 3 integers and returns 1 integer
    public static int twoNumbers(int valueA, int valueB, int valueC)
    {
        int formula = (valueA + valueB) * valueC;
        return formula;
    }
}