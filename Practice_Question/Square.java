import java.util.*;
public class Square {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int a=sc.nextInt();
        int square=a*a;
        System.out.println("The square of the given number is: "+square);
        byte b=4;
        char c='a';
        short s=512;
        int i=1000;
        float f=3.14f;
        double d=99.9954;
        int $=110;
        double result=(f*b)+(i%c)-(d*s);
        System.out.println(result);
        System.out.println($);
    }
}
