import java.util.*;
public class Time_Clock
{
   public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size:");
        int n=sc.nextInt();
        int i,j;
         for(i=n;i>0;i--)
        {
            int space=n-i,star=2*i;
            for(j=0;j<space;j++)
            {
                System.out.print(" ");
            }
            for(j=1;j<=star;j++)
            {
                System.out.print("*");
            }
            
            System.out.print("\n");
        }
        for(i=1;i<=n;i++)
        {
            int space=n-i,star=2*i;
            for(j=0;j<space;j++)
            {
                System.out.print(" ");
            }
            for(j=1;j<=star;j++)
            {
                System.out.print("*");
            }
            
            System.out.print("\n");
        }
        sc.close();
    }
}
