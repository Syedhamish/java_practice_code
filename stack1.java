import java.util.*;
public class stack1 {
    static void reverse(String s){
        Stack<Character>st=new Stack<>();
        for(int i=0;i<s.length();i++){
            st.push(s.charAt(i));
        }
        String result=" ";
        while(!st.isEmpty()){
            result+=st.pop();
        }
        System.out.print(result);
    }
    static boolean bracket(String S){
        Stack<Character>st=new Stack<>();
        for(int i=0;i<S.length();i++){
            char ch = S.charAt(i);
            
            if(ch=='('||ch=='{'||ch=='['){
                st.push(ch);
            }else{
            if(st.isEmpty()){
                return false;
            }
            char top=st.pop();
            if(ch == ')' && top != '(') {
                    return false;
                }

                if(ch == '}' && top != '{') {
                    return false;
                }

                if(ch == ']' && top != '[') {
                    return false;
                }
        }
        }
        return st.isEmpty();
    }
    public static void main(String[] args) {
        String s="hamish";
        reverse(s);
        String S="({[]})";
        System.out.print(bracket(S));
    }
}
