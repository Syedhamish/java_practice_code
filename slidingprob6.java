import java.util.*;
public class slidingprob6 {
    static int maximumconsecutive(String s){
     int maxlength=0;
     int left=0;
     HashSet<Character>set=new HashSet<>();
     for(int i=0;i<s.length();i++){
        while(set.contains(s.charAt(i))){
            set.remove(s.charAt(left));
            left++;
        }
        set.add(s.charAt(i));
        int length=i-left+1;
        maxlength=Math.max(maxlength, length);
     }
     return maxlength;
    }
    public static void main(String[] args) {
        String s="abcabcbb";
        int k=2;
        System.out.println(maximumconsecutive(s));
    }
}
