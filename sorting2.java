public class sorting2 {
    static void selectionsort(int[]arr){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            int minindex=i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[minindex]){
                    minindex=j;
                }
            }
            int temp=arr[i];
            arr[i]=arr[minindex];
            arr[minindex]=temp;
        }
        for(int sort:arr){
        System.out.print(sort+" ");
        }
    }
    public static void main(String[] args) {
        int[]arr={5,3,1,7,9,2};
        selectionsort(arr);
    }
}
