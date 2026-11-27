import java.util.*;
public class hashsetprob2 {
    public static void main(String[] args) {
        int []arr={1,2,3,4,4,5,5};
        // boolean answer=false;
        HashSet<Integer>set=new HashSet<>();
        // for(Integer num:arr){
        //     if(set.contains(num)){
        //          answer=true;
        //          System.out.println(num);
        //     }
        //     set.add(num);
        // }
        // System.out.println(answer);

        // remove duplicate element in array
        /* for(int num:arr){
            set.add(num);

        }
        System.out.println(set);
        */

        // count unique element in array
        for(int num: arr){
            set.add(num);
        }
        System.out.println(set.size());
}
}
