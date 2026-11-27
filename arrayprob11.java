/*public class arrayprob11 {
    static void movezero(int[]arr){
        int n=arr.length;
        for(int elements:arr){
            System.out.print(elements+" ");
        }
        System.out.println();
        int[] temp= new int[n];
        int index=0;
        for(int i=0;i<n;i++){
            if(arr[i]!=0){
                temp[index]=arr[i];
                index++;
            }
        }
        for (int j=0;j<n;j++){
            arr[j]=temp[j];
        }
    }
    public static void main(String[] args) {
        int []arr={1,0,2,0,3,4,0,7,8};
        movezero(arr);
        for(int element:arr){
            System.out.print(element+" ");
        }
    }
} */

//optimal solution
public class arrayprob11{
static void moveZeros(int[] arr) {
    int j = 0;
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] != 0) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            j++;
        }
    }
}
 public static void main(String[] args) {

        int[] arr = {1,0,2,0,3,4};

        moveZeros(arr);

        for(int num : arr){
            System.out.print(num + " ");
        }
    }
}
