public class linked8 {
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
        node n2=new node(3);
        node n3=new node(5);
        n1.next=n2;
        n2.next=n3;
        node head1=n1;

        node n4=new node(2);
        node n5=new node(4);
        node n6=new node(6);
        n4.next=n5;
        n5.next=n6;
        node head2=n4;
        node dummy=new node(-1);
        node temp=dummy;

        node temp1=head1;
        node temp2=head2;
        while(temp1!=null&&temp2!=null){
            if(temp1.data<=temp2.data){
                temp.next=temp1;
                temp1=temp1.next;
            }
            else{
                temp.next=temp2;
                temp2=temp2.next;
            }
            temp=temp.next;
        }
        if(temp1!=null){
            temp.next=temp1;
        }
        if(temp2!=null){
            temp.next=temp2;
        }

        // dummy node ka head
        node head=dummy.next;
        //print
        node print=head;
        while(print!=null){
            System.out.print(print.data+" - ");
            print=print.next;
        }
        System.out.print("null");

}
}

