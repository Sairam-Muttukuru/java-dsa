import java.util.Queue;
import java.util.Scanner;

class Queues{
    private int size;
    int[] queuearray;
    int front=-1,rear=-1;
    public Queues(int size)
    {
        this.size = size;
        queuearray = new int[size];
    }
    public boolean isEmpty()
    {
        if(front==-1 || front>rear)
        {
            return true;
        }
        return false;
    }
    public boolean isFull()
    {
        if(front ==-1 || front>rear)
        {
            return false;
        }
        return true;
    }
    public void enqueue(int value)
    {
        if(rear == size-1) {
            System.out.println("queue is overflow");
            return;
        }
        front =0;
        queuearray[++rear] = value;
        System.out.println("The element inserted in the queue is "+queuearray[rear]);
    }
    public void dequeue()
    {
        if(front>rear){
            System.out.println("queue is underflow");
            return;
        }
        System.out.println(queuearray[front++]+" is deleted now in the queue");
    }
}
public class QueueArray {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the size of the queue: ");
        int n = s.nextInt();
        Queues queue  = new Queues(n);
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        System.out.println("is my queue is full: "+queue.isFull());
        System.out.println("deletion starts now ");
        queue.dequeue();
        queue.dequeue();
        queue.dequeue();
        queue.dequeue();
        queue.dequeue();
        System.out.println("is my queue Empty : "+queue.isEmpty());
    }
}
