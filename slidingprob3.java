import java.util.*;
public class slidingprob3 {
    static int maxconsecutivelength(int[]arr,int k){
        int left=0;
        int sum=0;
        int maxlength=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            while(sum>k){
                sum=sum-arr[left];
                left++;

            }
            int length=i-left+1;
            maxlength=Math.max(maxlength, length);
        }
        return maxlength;
    }
    public static void main(String[]args){
        int[]arr={2,1,5,1,3,2};
        int k=7;
        System.out.println(maxconsecutivelength(arr, k));
    }
}
