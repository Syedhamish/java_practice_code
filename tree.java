public class tree {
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
    //preorder >root+left+right
    static void printtree(node root){
        if(root==null){
            return;
        }
        System.out.println(root.data+" ");
        printtree(root.left);
        printtree(root.right);
    }
    public static void main(String[] args) {
        node root=new node(10);
        root.left=new node(5);
        root.right=new node(12);
        root.left.left=new node(2);
        root.left.right=new node(6);
        printtree(root);
    }
}
