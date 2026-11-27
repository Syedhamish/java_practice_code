import java.util.HashSet;

public class linked7 {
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
        node n3=new node(2);
        node n4=new node(4);
        node n5=new node(2);
        n1.next=n2;
        n2.next=n3;
        n3.next=n4;
        n4.next=n5;
        node head=n1;
        HashSet<Integer>set=new HashSet<>();
        node prev=null;
        node temp=head;
        while(temp!=null){
            if(set.contains(temp.data)){
                prev.next=temp.next;
            }
            else{
                set.add(temp.data);
                prev=temp;
            }
            temp=temp.next;
        }

    //print
    temp=head;
    while(temp!=null){
        System.out.print(temp.data+" - ");
        temp=temp.next;
    }
    System.out.print("null");
}
}
