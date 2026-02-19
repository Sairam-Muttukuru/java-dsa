import java.util.ArrayList;
import java.util.Scanner;

public class Min_Max {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Integer> al = new ArrayList<>();
        int n =s.nextInt();
        for(int i=0;i<n;i++)
        {
            al.add(s.nextInt());
        }
        System.out.println(al);
        int min = al.get(0);
        int max = al.get(0);
        for(int i=0;i<al.size();i++)
        {
            if(al.get(i)<min)
            {
                min = al.get(i);
            }
            if(al.get(i)>max)
            {
                max = al.get(i);
            }
        }
        System.out.println("minimum value is "+min);
        System.out.println("maximum value is "+max);

    }
}
