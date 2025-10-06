import java.util.*;
class star
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of rows");
        int n=sc.nextInt();
        int space = n - 1;
        for (int i = 1; i <= n; i++) {
            // Print leading spaces
            int star=2*i-1;
            
            for (int s = 1; s <= space; s++) {
                System.out.print(" ");
            }
            // Print stars
            for (int j = 1; j <= star; j++) {
                System.out.print("*");
            }
            System.out.println();
            space--;
        }
        space = 1;
        for (int i = n-1; i>=1; i--) {
            // Print leading spaces
            int star=2*i-1;
            for (int s = 1; s <= space; s++) {
                System.out.print(" ");
            }
            // Print stars
            for (int j = 1; j <= star; j++) {
                System.out.print("*");
            }
            System.out.println();
            space++;
        }
        sc.close();
    }
}