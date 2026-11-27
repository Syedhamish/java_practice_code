import java.util.HashSet;

public class hashsetprob4 {
    // intersection
    static HashSet<Integer> intersection(int[]arr1,int[]arr2){
        HashSet<Integer>set=new HashSet<>();
        HashSet<Integer>result=new HashSet<>();
        for(int num:arr1){
            set.add(num);
        }
        for(int num:arr2){
            if(set.contains(num)){
                result.add(num);
            }
        }
       //System.out.println( result);
       return result;
       /*
       for(int num:arr1){
            set.add(num);
        }
        int[]result=new int[arr1.length];
        int k=0;
        for(int num:arr2){
            if(set.contains(num)){
                result[k]=num;
                k++;
            }
            set.remove(num);
        }
        int[]answer=new int[k];
        for(int i=0;i<k;i++){
            answer[i]=result[i];
        }
           for (int num : answer) {
        System.out.print(num + " ");
    }
        return answer;
         */

    }
    public static void main(String[] args) {
        int[]arr1={1,2,3,4,5,6};
        int[]arr2={2,3,5,9,8,7};
        System.out.println(intersection(arr1, arr2));
    }
}
