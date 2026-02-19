import java.util.*;
class Node{
    int val;
    Node left,right;
    public Node(int val)
    {
        this.val = val;
        left = right = null;
    }
}
public class BinaryTree {
    Node root;
    public Node insert(Node root,int val)
    {
        if(root==null)
        {
            return new Node(val);
        }
        if(val<root.val)
        {
            root.left = insert(root.left,val);
        }
        else{
            root.right = insert(root.right,val);
        }
        return root;
    }
    public void inorder(Node root)
    {
        if(root==null)
            return;
        inorder(root.left);
        System.out.println(root.val);
        inorder(root.right);
    }
    public boolean search(Node root,int val)
    {
        if(root == null)
        {
            return true;
        }
        if(root.val==val)
        {
            return true;
        }
        if(val<root.val)
        {
            return search(root.left,val);
        }
        return search(root.right,val);
    }

    public static void main(String[] args) {
        BinaryTree bs = new BinaryTree();
        int n = 7;
        Scanner s = new Scanner(System.in);
        for (int i=0;i<n;i++) {
            int data = s.nextInt();
            bs.root = bs.insert(bs.root, data);
        }
        System.out.println("inorder traversal : ");
        bs.inorder(bs.root);
        System.out.println("is -10 available: "+bs.search(bs.root,-10));
    }
}

