import java.util.*;
public class stringprob1 {
    public static void main(String[] args) {
        String str1="hello";
        String str2="hello";
        char first=str1.charAt(0);
        Scanner sc = new Scanner(System.in);
        String str3= sc.nextLine();
        System.out.println(str3);
        //String str4=sc.next();
        //System.out.println(str4);
        if(str1.compareTo(str2)<0){
            System.out.println("string are equal");
        }
        else{
            System.out.println("string are not equal");
        }

    }
}
