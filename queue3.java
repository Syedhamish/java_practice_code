public class queue3 {
    static class node{
        int data;
        node next;
        node(int data){
            this.data=data;
            this.next=null;
        }
    }
    static class queue{
        node front;
        node rear;
        queue(){
            front=null;
            rear=null;
        }
        void enqueue(int x){
            node newnode=new node(x);
            if(rear==null){
                front=rear=newnode;
                return;
            }
            // rear baad new node
            rear.next=newnode;
            rear=newnode;
            // remove element
        }
        int dequeue(){
            if(front==null){
                return -1;
            }
            int value =front.data;
            front=front.next;
            //queue empty ho gai
            if(front==null){
                rear=null;
            }
            return value;
        }
        //front element check
        int peek(){
            if(front==null){
                return -1;
            }
            return front.data;
        }
    }
    public static void main(String[] args) {
        queue q=new queue();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        System.out.println();
        System.out.println(q.dequeue());
        System.out.println(q.peek());
    }
}
