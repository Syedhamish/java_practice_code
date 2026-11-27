public class binaryprob7 {
    static int minimuminrotated(int[] arr) {

        int low = 0;
        int high = arr.length - 1;
        int ans=Integer.MAX_VALUE;
        while(low<=high){
            if(arr[low]<=arr[high]){
                ans=Math.min(arr[low], ans);
            }

            int mid=low+(high-low)/2;
            if(arr[low]<=arr[mid]){
                ans=Math.min(ans,arr[low]);
                // right side jayega phir
                low=mid+1;
            }
            else{
                ans=Math.min(ans, arr[mid]);
                high=mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int []arr={4,5,6,7,0,1,2,3};
        System.out.println(minimuminrotated(arr));
    }
}
