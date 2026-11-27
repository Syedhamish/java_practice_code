import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class queue{
    static void reverse(Queue<Integer> q) {
        Stack<Integer> st = new Stack<>();
        // Queue → Stack
        while(!q.isEmpty()) {
            st.push(q.poll());
        }
        // Stack → Queue
        while(!st.isEmpty()) {
            q.offer(st.pop());
        }
    }
    public static void main(String[] args) {
        Queue<Integer> q=new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.offer(5);
        
    }
}