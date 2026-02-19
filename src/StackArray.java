import java.util.Scanner;

class Stacks{
    private int size;
    private int[] stackarray;
    private int top = -1;
    public Stacks(int size)
    {
        this.size = size;
        stackarray = new int[size];
    }
    public void push(int value)
    {
        if(top == size-1){
            System.out.println("statck is overflow");
            return;
        }
        System.out.println(value+" is pushed into the stack");
        stackarray[++top] = value;
    }
    public void pop()
    {
        if(top==-1)
        {
            System.out.println("Stack is underflow");
            return;
        }
        System.out.println(stackarray[top--]+" element is poped from the stack");

    }
    public void peek()
    {
        if(top==-1)
        {
            System.out.println("stack is underflow");
            return;
        }
        System.out.println(stackarray[top]+" is the peek of the stack");
    }
    public boolean isEmpty()
    {
        return top==-1;
    }
    public boolean isFull()
    {
        return top == size-1;
    }
    public void size(){
        System.out.println(top+1+" is the size of the stack");
    }
    public void display()
    {
        for(int ele : stackarray)
        {
            if(ele==0) continue;
            System.out.print(ele+" ");
        }
    }
}
public class StackArray {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the size of the stack: ");
        int n = s.nextInt();
        Stacks stack = new Stacks(n);
        stack.push(10);
        stack.push(20);
        stack.push(80);
        stack.peek();
        stack.pop();
        System.out.println(stack.isEmpty());
        stack.size();
        stack.display();
    }
}
