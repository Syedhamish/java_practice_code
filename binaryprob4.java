public class binaryprob4 {
     static int lowerbound(int[]arr ,int target){
        int ans=arr.length;
        int high=arr.length-1;
        int low=0;
        while(low <= high) {
      	int mid = low + (high - low)/2;
        if(arr[mid]>=target){
            high=mid-1;
            ans=mid;
        }
        else{
            low= mid+1;
        }

    }
    return ans;
}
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
    int[]arr={1,2,3,4,4,8,9};
    int target=4;
  int lb=lowerbound(arr, target);
  if(lb==arr.length||arr[lb]!=target){
    System.out.println("-1,-1");
  }
  else{
    int up=upperbound(arr, target);
    int first=lb;
    int last=up-1;
    System.out.println("first "+first+" and last "+last);
  }
}
}