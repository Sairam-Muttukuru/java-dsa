class NodeLL{
    int data;
    NodeLL next;
    NodeLL(int data){
        this.data = data;
        next = null;
    }
    NodeLL(int data,NodeLL next)
    {
        this.data = data;
        this.next = next;
    }
}
public class SinglyLL {
    NodeLL head;
    NodeLL tail;
    public void InsertFirst(int data)
    {
        NodeLL newNode = new NodeLL(data);
        if(head==null)
        {
            head =tail= newNode;
            tail.next = null;
            System.out.println(data+" is added at the first of the list");
            return;
        }
        newNode.next = head;
        head = newNode;
        System.out.println(data+" is added at the first of the list");
    }
    public void InsertLast(int data)
    {
        NodeLL newNode = new NodeLL(data);
        if(head==null){
            head = newNode;
            tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
        System.out.println(newNode.data+" is added to the last of the list.. ");
    }
    public int size(){
        if(head==null)
        {
            return 0;
        }
        int size = 0;
        NodeLL temp = head;
        while(temp!=null){
           size++;
           temp = temp.next;
        }
        return size;
    }
    public void display(){
        NodeLL temp = head;
        while(temp.next!=null)
        {
            System.out.print(temp.data+"->");
            temp = temp.next;
            if(temp==tail)
            {
                System.out.print(tail.data);
            }
        }
        System.out.println();
    }
    public void removeFirst()
    {
        if(head==null){
            tail = null;
            return;
        }
        int data = head.data;
        head = head.next;
        if(head==null)
        {
            tail = null;
        }
        System.out.println("the "+data+" in the Linked list is deleted");
    }
    public void removeLast()
    {
        if(head==null)
        {
            System.out.println("The list is empty !.. , try to insert something");
            return;
        }
        if(head==tail)
        {
            System.out.println("The data is"+tail.data+"is removed");
            head = null;
            tail=null;
            return;
        }
        NodeLL temp = head;
        while(temp.next!=tail)
        {
            temp = temp.next;
        }
        temp.next = null;
        int data = tail.data;
        System.out.println(data+" is removed from the last !..");
        tail = temp;
    }
    public static void main(String[] args) {
        SinglyLL ll = new SinglyLL();
        ll.InsertFirst(10);
        ll.InsertLast(20);
        ll.InsertLast(30);
        ll.InsertLast(40);
        ll.display();
//        ll.removeFirst();
//        ll.removeLast();
        System.out.println("the size of the linked list is : "+ll.size());
    }
}
