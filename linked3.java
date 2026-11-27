public class linked3 {
    static class node{
        int data;
        node next;
        node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static void main(String[]args){
        node n1=new node(1);
        node n2=new node(2);
        node n3=new node(3);
        n1.next=n2;
        n2.next=n3;
        node head=n1;

        // new node
        node newnode=new node(4);
        node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newnode;

    //print step
        temp=head;
        //traverse
        while(temp!=null){
            System.out.print(temp.data+"-");
            temp=temp.next;
        }
        System.out.print("null");
    }
}
