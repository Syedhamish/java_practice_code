import java.util.HashSet;

public class hashsetprob5 {
    static void union(int[]arr1, int[]arr2){
        HashSet<Integer>set=new HashSet<>();
        //union
        for(int num:arr1){
            set.add(num);
        }
        for(int num:arr2){
                set.add(num);
        }
        System.out.println(set);
    }
    public static void main(String[] args) {
        int[]arr1={1,2,3,4,5};
        int[]arr2={2,7,8,4};
        union(arr1, arr2);
    }
}
