import java.util.*;
public class Binary {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the array elements: ");
        for(int i=0;i<n;i++)
        {
            arr[i] = s.nextInt();
        }
        System.out.println("Enter the target number: ");
        int target = s.nextInt();
        int ind = Arrays.binarySearch(arr,target);
        if(ind>0)
        {
            System.out.println("target element "+target+" is found at index "+ind);
        }
        else{
            System.out.println("target element is not found");
        }
    }
}
