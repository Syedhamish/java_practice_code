import java.util.*;
public class slidingprob4 {
    static int maximumlength(int[]arr, int k){
        int left=0;
        int maxlength=0;
        int zeroscount=0;
         for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                zeroscount++;
            }
            while(zeroscount>k){
                if(arr[left]==0){
                    zeroscount--;
                }
                left++;
            }
            int length=i-left+1;
            maxlength=Math.max(maxlength, length);
        }
        return maxlength;
    }
    public static void main(String[]args){
        int[]arr={1,0,1,1,0,0,1,1};
        int k=2;
        System.out.println(maximumlength(arr, k));
    }

    //    for(int i=0;i<arr.length;i++){
    //     if(arr[i]==0){
    //         zeroscount++;
    //     }
    //    if(zeroscount==k){
    //     int length=i-left+1;
    //     maxlength=length;
    //    }
    //    }
    //    return maxlength;
    // }
    // public static void main(String[] args) {
    //     int[]arr={1, 0, 1, 1, 0, 0, 1};
    //     int k=2;
    //     System.out.println(maximumlength(arr, k));
    // }

}
