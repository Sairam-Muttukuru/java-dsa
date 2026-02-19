import java.util.Scanner;
import java.util.Arrays;
import java.util.ArrayList;
public class Al {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<String> al = new ArrayList<>();
        al.add("Sai"); // add the objects
        al.add("Ram");
        al.add("Nani");
        al.add("Abhi");
        al.add("Paul");
        System.out.println(al);
        al.remove("Ram"); // remove the objects
        System.out.println(al);
        al.set(1,"Saitama"); // update based on the index
        System.out.println(al);
        al.remove(1);// remove based on index.
        System.out.println(al);
        System.out.println(al.contains("Sai")); //checks wheteher the object is present or not.
    }
}
