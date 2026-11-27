public class binary1 {
    static int binarysearch(int[]arr , int low, int high, int target){
        if(low>high){
            return -1;
        }
        int mid=low + (high - low) / 2;
        if(arr[mid]==target){
            return mid;
        }
        else if(arr[mid]<target){
            return binarysearch(arr, mid+1, high, target);
        }
        else{
            return binarysearch(arr, low,mid-1, target);
        }

        
    }
    public static void main(String[] args) {
        int[]arr={1,2,3,4,6,7};
        System.out.println(binarysearch(arr,0, arr.length-1, 7));
    }
}
