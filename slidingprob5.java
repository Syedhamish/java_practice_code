import java.util.*;
public class slidingprob5 {
    static int maxconsecutivelength(int[]arr,int k){
        int left=0;
        int sum=0;
        int maxlength=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            while(sum>=k){
                int length=i-left+1;
            maxlength=Math.min(maxlength, length);
            sum=sum-arr[left];
                left++;
            }
        }
        return maxlength;
    }
    public static void main(String[]args){
        int[]arr={2, 3, 1, 2, 4, 3};
        int k=7;
        System.out.println(maxconsecutivelength(arr, k));
    }
}