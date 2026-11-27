public class binary3 {
    static int upperbound(int[]arr ,int target){
        int ans=arr.length;
        int high=arr.length-1;
        int low=0;
        while(low <= high) {
      	int mid = low + (high - low)/2;
        if(arr[mid]>target){
            high=mid-1;
            ans=mid;
        }
        else{
            low= mid+1;
        }

    }
    return ans;
}
public static void main(String[] args) {
    int []arr={1,2,2,3,4,9};
    System.out.println(upperbound(arr, 2));
}
}
