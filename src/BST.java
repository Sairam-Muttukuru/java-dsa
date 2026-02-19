//public class Node{
//    int data;
//    Node left;
//    Node right;
//    public Node(int data)
//    {
//        this.data = data;
//        left = right = null;
//    }
//}
public class BST {
    Node root;
    public Node insert(Node root,int data)
    {
        if(root==null)
        {
            return new Node(data);
        }
        else if(data<root.val)
        {
            root.left = insert(root.left,data);
        }
        else if(data>root.val)
        {
            root.right =  insert(root.right,data);
        }
        return root;
    }
    public void insert(int value)
    {
        root = insert(root,value);
    }
    public boolean search(Node root,int value)
    {
        if(root==null)
        {
            return false;
        }
        else if (root.val==value)
        {
                return true;
        }
        else if(value<root.val)
        {
            return search(root.left,value);
        }
        else if(value>root.val)
        {
            return search(root.right,value);
        }
        return false;
    }
    public void inorder(Node root)
    {
        if(root!=null)
        {
            inorder(root.left);
            System.out.print(root.val+" ");
            inorder(root.right);
        }
    }
    public static void main(String[] args) {
        BST tree = new BST();
        tree.insert(6);
        tree.insert(1);
        tree.insert(4);
        tree.insert(0);
        tree.insert(2);
        tree.insert(7);
        tree.insert(3);
        System.out.println(tree.search(tree.root,2));
        System.out.println("Binary search tree traversal: ");
        tree.inorder(tree.root);
    }
}