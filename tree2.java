public class tree2 {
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
    // postorder>left+right+root sabse phele depth me jayega left ke phir left ke right me 
    static void postorder(node root){
        if(root == null){
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.println(root.data);
    }
    public static void main(String[] args) {
        node root = new node(30);
        root.left = new node(20);
        root.right = new node(40);
        root.left.left = new node(10);
        root.left.right =new node(15);
        root.right.left = new node(35);
        root.right.right = new node(45);
        root.left.left.left = new node(5);
        postorder(root);
    }
}
