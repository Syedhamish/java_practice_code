import org.w3c.dom.Node;

public class tree1 {
    static class node{
        int data;
        node left;
        node right;
        node(int data){
            this.data=data;
            this.left=null;
            this.right=null;

        }
    }
    //count heightof the tree
    static int height(node root){
        if(root==null){
            return 0;
        }
        int leftheight=height(root.left);
        int rightheight=height(root.right);
        return 1+ Math.max(leftheight,rightheight);
    }

    // count total nodes 
     static int countNodes(node root) {
        if (root == null) {
            return 0;
        }

        return 1 + countNodes(root.left)+ countNodes(root.right);
    }
    // inorder >left+root+right sabse phele depth me jayega left ke 
    static void inorder(node root){
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.println(root.data);
        inorder(root.right);
    }
    
    public static void main(String[] args) {
        node root=new node(30);
        root.left=new node(20);
        root.right=new node(40);
        root.left.left=new node(10);
        root.left.right=new node(15);
        root.right.left=new node(35);
        root.right.right=new node(45);
        root.left.left.left= new node(5);
        inorder(root);
        int count= countNodes(root);
        System.out.println("height: "+height(root));
        System.out.println("total nodes: "+count);
    }
}
