import java.util.*;
public class Stringpractice {
    static String toallhashes(String s){

    
    StringBuilder hashes=new StringBuilder();
    StringBuilder str=new StringBuilder();
    for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        if(ch=='#'){
            hashes.append(ch);
        }
        else{
            str.append(ch);
        }
    }
    return hashes.toString()+str.toString();
    }
    public static void main (String[]arg){
        String s="hami##sh#Nehal";
        System.out.println(toallhashes(s));
    }
}
