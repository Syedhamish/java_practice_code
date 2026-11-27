import java.util.*;
public class slidingprob13 {
    static int longestmaximumlength(int[]arr,int k){
    int left=0;
    int maxlength=Integer.MAX_VALUE;
    int sum=0;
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
        int[]arr={7,5,1,2,4,3};
        int k=7;
        System.out.println(longestmaximumlength(arr,k));
    }
}
