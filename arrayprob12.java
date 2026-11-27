import java.util.*;
public class arrayprob12 {
    static int linearsearch(int[]arr,int number){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==number){
            return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[]arr={1,2,3,1,5,4};
        int number=5;
        int ans=linearsearch(arr, number);
        System.out.println(ans);
    }
}
