public class linked6 {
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
        node n2= new node(2);
        node n3=new node(3);
        n1.next=n2;
        n2.next=n3;
        n3.next=n2;
        node head=n1;
        node slow=head;
        node fast=head;
        boolean cycle=false;
        while(fast!=null&&fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                cycle=true;
                break;
            }
        }
        if(cycle){
            System.out.println("cycle found");
        }else{
            System.out.println("not found");
        }
    }
}
