import java.util.HashSet;

public class hashsetprob6 {
    static void longestconsecutive(int[]arr){
        HashSet<Integer>set=new HashSet<>();
        for(int num:arr){
            set.add(num);
        }
        int max=0;
        for(int num:arr){
            if(!set.contains(num-1)){
                 int count =1;
                int current=num;
                while(set.contains(current+1)){
                    count++;
                    current++;
                }
                max=Math.max(max,count);
            }
        }
        System.out.println(max);
    }
    public static void main(String[] args) {
        int[]arr={100,4,33,1,3,2};
        longestconsecutive(arr);
    }
}
