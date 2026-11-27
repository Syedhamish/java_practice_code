import java.util.*;

public class hashsetprob7 {
    static void firstrepeating(int[]arr){
        HashSet<Integer>set=new HashSet<>();

      /*   //first repeating number
        for(int num:arr){
            if(set.contains(num)){
                System.out.println(num);
                break;
            }
            set.add(num);
        }
    }
    public static void main(String[] args) {
        int[]arr={1,2,4,3,2,4,5,3};
        firstrepeating(arr);
*/
    //missing value find
    for(int num:arr){
        set.add(num);
    }
    for(int i=1;i<arr.length;i++){
        if(!set.contains(i)){
            System.out.println(i);
            break;
        }
    }
    }
    public static void main(String[] args) {
        int[]arr={1,2,4,5,6};
        firstrepeating(arr);
    }
}

