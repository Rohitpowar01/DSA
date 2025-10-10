import java.util.*; 
public class Palindrome_Num 
    {
    public static void main(String[] args) {
        
        Scanner s=new Scanner(System.in);
        System.out.print("Enter the size:");
        int n=s.nextInt();
        int i,j;
        for(i=1;i<=n;i++)
        {
            int space=n-i;
            for(j=0;j<space;j++)
            {
                System.out.print(" ");
            }
            for(j=1;j<=i;j++)
            {
                System.out.print(j);
            }
            for(j=i-1;j>=1;j--)
            {
                System.out.print(j);
            }
            
            System.out.print("\n");
        }
         for(i=n;i>0;i--)
        {
            int space=n-i;
            for(j=0;j<space;j++)
            {
                System.out.print(" ");
            }
            for(j=1;j<=i;j++)
            {
                System.out.print(j);
            }
            for(j=i-1;j>=1;j--)
            {
                System.out.print(j);
            }
            
            System.out.print("\n");
        }
    }
}