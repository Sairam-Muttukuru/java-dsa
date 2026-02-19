import java.util.Arrays;
import java.util.Scanner;
public class Arr {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
//        int[] arr = new int[5];
//        arr[0] =1;
//        arr[1] = 2;
//        arr[2]=3;
//        arr[3]=4;
//        arr[4]=5;
//        System.out.println(Arrays.toString(arr));
//        System.out.println("Enter the size of the array: ");
//        int n = s.nextInt();
//        int[] arr1 = new int[n];
//        for(int i=0;i<n;i++)
//        {
//            System.out.println("Enter the marks of student "+(i+1)+": ");
//            arr1[i] = s.nextInt();
//        }
//        System.out.println(Arrays.toString(arr1));
        System.out.println("Enter the row size of the array: ");
        int r = s.nextInt();
        System.out.println("Enter the col size of the array: ");
        int c = s.nextInt();
        int[][] arr = new int[r][c];
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                System.out.println("value of arr["+i+"]"+"["+j+"] : ");
                arr[i][j] = s.nextInt();
            }
        }
        for(int[] arr1:arr){
            System.out.println(Arrays.toString(arr1));
        }
    }
}
