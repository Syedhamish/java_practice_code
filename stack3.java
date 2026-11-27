import java.util.*;

import org.w3c.dom.Node;

public class stack3{
    static class node{
        int data;
        node next;
        node(int data){
            this.data=data;
            this.next=null;
        }

    }
    static class stack{
        node top;
        stack(){
            this.top=null;
        }
    
    void push(int x) {

        node newNode = new node(x);

        newNode.next = top;
        top = newNode;
}
int pop(){
    if(top==null){
        return -1;
    }
    int value =top.data;
    top=top.next;
    return value;
}
int peek() {

        if(top == null) {
            return -1;
        }

        return top.data;
    }
}
public static void main(String[] args) {
     stack st = new stack();

        st.push(10);
        st.push(20);
        st.push(30);
        System.out.println(st.pop());
        System.out.println(st.pop());
        System.out.println(st.pop());
        System.out.println(st.pop());
        System.out.println(st.peek());

}
}