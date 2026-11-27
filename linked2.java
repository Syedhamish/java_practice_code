public class linked2 {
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
        n1.next=n2;
        n2.next=n3;
        //  System.out.println(n1.data);
        // System.out.println(n1.next.data);
        // System.out.println(n2.next.data);
        // System.out.println(n3.next);
        node head=n1;

        //add new node at begining 
        node newnode=new node(0);
        newnode.next=head;
        head=newnode;
        node newnode2=new node(5);
        node temp=head;
        // add in last 
int target=2;
boolean result=false;
        while(temp.next!=null){
            if(temp.data==target){
                result=true;
            }
            temp=temp.next;
        }
        temp.next=newnode2;
        //print 
         temp=head;
        while(temp!=null){
            System.out.print(temp.data + "-");
            temp = temp.next;
        }
         System.out.println("null");
         System.err.println(result);
    }
}
