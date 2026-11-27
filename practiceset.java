import java.util.*;
public class practiceset {
    static boolean palindrome(String s){
        String ch=s.toLowerCase();
        int left=0;
        int right=ch.length()-1;
        while(left<right){
            if(ch.charAt(left)!=ch.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public static void main(String[] args) {
        String s ="saas";
        System.out.println(palindrome(s));
    }
}
