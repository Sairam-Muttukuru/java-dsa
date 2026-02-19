import java.util.*;

public class Hash {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String st = s.nextLine();
        String[] arr = st.split(" ");
        HashMap<String,Integer> hs = new HashMap<>();
        for(int i=0;i<arr.length;i++)
        {
            hs.put(arr[i],hs.getOrDefault(arr[i],0)+1);
        }
        System.out.println(hs);
        System.out.println("Enter the number: ");
        ArrayList<String> al = new ArrayList<>();
        int n = s.nextInt();
        for(Map.Entry<String,Integer> ele : new HashMap<>(hs).entrySet())
        {
            if(ele.getValue()>n)
            {
                al.add(ele.getKey());
            }
        }
        for(String nam : al)
        {
            hs.remove(nam);
        }
        System.out.println(hs);
        TreeMap<String,Integer> ts = new TreeMap<>(hs);
        System.out.println(ts);
        LinkedHashMap<String,Integer> ls = new LinkedHashMap<>(ts);
        System.out.println(ls);
        
    }
}
