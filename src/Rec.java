public class Rec {

    public static void main(String[] args) {
        num(107);
    }
    public static void num(int n)
    {
        if(n%2==0 && n>=0) {
            System.out.print(n + " ");
            num(n - 2);
        }
    }
}
