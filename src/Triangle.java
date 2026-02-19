import java.util.*;
public class Triangle {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the row size: ");
        int rows = s.nextInt();
        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<rows-i-1;j++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<2*i+1;j++)
            {
                System.out.print("*");
            }
            for(int j=0;j<rows-i-1;j++)
            {
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}
