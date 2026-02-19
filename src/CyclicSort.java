import java.util.*;
public class CyclicSort {
    public static void main(String[] args) {
        int[] arr = {1,3,4,2,2};
        for(int i=0;i<arr.length;)
        {
            int c = arr[i]-1;
            if(arr[i]!=arr[c]){
                swap(arr,i,c);
            }
            else{
                i++;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
    public static void swap(int[] arr,int a,int b)
    {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}
