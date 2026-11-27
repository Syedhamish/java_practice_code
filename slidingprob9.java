public class slidingprob9 {
    static int maxconzeros(int[]arr,int k){
        int left=0;
        int maxlength=0;
        int zerocount=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                zerocount++;
            }
            while(zerocount>k){
                if(arr[left]==0){
                    zerocount--;
                }
                left++;
            }
            int length=i-left+1;
            maxlength=Math.max(length,maxlength);
        }
        return maxlength;
    }
    public static void main(String[] args) {
        int[]arr={1,0,1,1,0,0,1,1};
        int k=2;
        System.out.println(maxconzeros(arr, k));
    }
}
