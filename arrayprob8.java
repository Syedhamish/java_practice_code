public class arrayprob8 {
    public static void main(String[] args) {
        int[]arr= {1,2,3,4,5};
        int temp1=arr[0];
        int temp2=arr[1];
        for(int i=1;i<arr.length;i++){
            arr[i-1]=arr[i];
        }
        arr[arr.length-1]=temp1;
         for (int k = 0;k<arr.length; k++) {
            System.out.print(arr[k] + " ");
        }
    }

}
