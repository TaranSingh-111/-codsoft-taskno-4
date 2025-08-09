import java.util.*;
public class UserInput {

    private static Scanner sc=new Scanner(System.in);

    public static String getBaseCurrency()
    {
        System.out.println("ENTER BASE CURRENCY");
        return sc.nextLine().trim().toUpperCase();
    }

    public static String getTargetCurency()
    {
        System.out.println("ENTER TARGET CURRENCY");
        return sc.nextLine().trim().toUpperCase();
    }

    public static double getAmount()
    {
        System.out.println("ENTER THE AMOUNT");
        while(!sc.hasNextDouble())
        {
            System.out.println("Invalid Amount. Please enter a number");
            sc.next();
        }
        return sc.nextDouble();
    }
}
