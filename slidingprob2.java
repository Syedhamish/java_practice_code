import java.util.*;
public class slidingprob2 {
    static int maximumones(int[]arr,int k){
        int count=0;
        for(int i=0;i<k;i++){
            if(arr[i]==1){
                count+=arr[i];
            }
        }
         int maxcount=count;
        for(int i=k;i<arr.length;i++){
                count=count-arr[i-k]+arr[i];
                maxcount=Math.max(maxcount,count);
           
        }
        return maxcount;
    }
    public static void main(String[]args){
        int[]arr={1,1,1,1,1,0,1,0,1};
        int k=3;
        System.out.println(maximumones(arr, k));
    }
}
