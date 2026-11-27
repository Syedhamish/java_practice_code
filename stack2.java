import java.util.*;

public class stack2 {
    static void removeadjacentduplicate(String s){
        Stack<Character>st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
           if(!st.isEmpty()&&st.peek()==ch){
            st.pop();
           }
           st.push(ch);
        }
        System.out.println(st);
    }
    public static void main(String[] args) {
        String s="abbabcda";
        removeadjacentduplicate(s);
    }
}
