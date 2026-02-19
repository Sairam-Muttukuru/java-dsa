import java.util.Scanner;

public class SlidingWindow {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = s.nextInt();
        System.out.println("Enter the elements in the array: ");
        int[] arr = new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i] = s.nextInt();
        }
        System.out.println("Enter the window size: ");
        int win = s.nextInt();
        int w=win;
        int sum=Integer.MIN_VALUE;
        for(int i=0;i<=n-win;i++)
        {
            sum=Integer.MIN_VALUE;
            for(int j=i;j<w+i;j++)
            {
                sum=Math.max(arr[j],sum);
            }
            System.out.print(sum+" ");
        }
    }
}
