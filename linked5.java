public class linked5 {
    static class node{
        int data;
        node next;
        node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static void main(String[] args) {
        node n1=new node(1);
        node n2=new node(2);
        node n3=new node(3);
        node n4=new node(4);
        node n5=new node(5);
        node n6=new node (6);
        node n7=new node(7);
        node n8=new node(8);
        n1.next=n2;
        n2.next=n3;
        n3.next=n4;
        n4.next=n5;
        n5.next=n6;
        n6.next=n7;
        n7.next=n8;
        node head=n1;

        //reverse linkedlist
       /*
        node prev=null;
        node current=head;
        while(current!=null){
            node next=current.next; // store/save node
            current.next=prev;
            prev=current;
            current=next;
        }
        head=prev;
        node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" - ");
            temp=temp.next;
        }
        System.out.print("null");
        */

        //find middle value of the linked list slow and fast pointer technique use 
        node slow=head;
        node fast=head;
        while(fast!=null&&fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        System.out.println(slow.data);
    }
}
