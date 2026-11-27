import java.util.*;
public class hashmapprob3 {
    static void frequency(int[]arr){
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int num:arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int num:map.keySet()){
            System.out.println(num+"="+map.get(num));
        }
    }
    public static void main(String[] args) {
        int[]arr={1,2,3,1,3,2,3,4};
        frequency(arr);
    }
}
