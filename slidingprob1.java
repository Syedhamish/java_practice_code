import java.util.*;
public class slidingprob1{
    static double maxconsecutivesum(int[]arr,int k){
        double windowsum=0;
        for(int i=0;i<k;i++){
            windowsum+=arr[i];

        }
        double maxsum=windowsum;
        //sliding window moving
        for(int i=k;i<arr.length;i++){
            windowsum=windowsum-arr[i-k]+arr[i];
            maxsum=Math.max(maxsum, windowsum);
        }
        return maxsum;
    }
    public static void main(String[] args) {
        int[]arr={1, 3, 2, 6, -1, 4, 1, 8, 2};
        int k=5;
        System.out.println(maxconsecutivesum(arr, k));

    }
}