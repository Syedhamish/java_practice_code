public class binaryprob5 {
    static int firstoccurance(int[]arr, int target){
        int low=0;
        int high = arr.length-1;
        int ans=-1;
        while(low<=high){
            int mid= low+(high-low)/2;
            if(arr[mid]==target){
                ans=mid;
                high=mid-1;
            }
            else if(arr[mid]<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
         return ans;
    }
    static int lastoccurance(int[]arr, int target){
        int low=0;
        int high = arr.length-1;
        int ans=-1;
        while(low<=high){
            int mid= low+(high-low)/2;
            if(arr[mid]==target){
                ans=mid;
                low=mid+1;
            }
             else if(arr[mid]<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {

        int[] arr = {1,2,3,4,4,4,8,9};
        int target = 4;

        int first = firstoccurance(arr, target);
        int last = lastoccurance(arr, target);

        System.out.println("First Occurrence = " + first);
        System.out.println("Last Occurrence = " + last);
    }
}
