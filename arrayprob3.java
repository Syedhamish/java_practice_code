import java.util.Arrays;
public class arrayprob3 {
    public static void main(String[]args){
        int arr[]={1,8,5,9,2,3,7};
     /*   print(arr);
        Arrays.sort(arr);
        print(arr);
        System.out.println("largest element "+arr[arr.length - 1]);
    }
    public static void print(int[]arr) {
         for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
       System.out.println( );
        */
       //***************************************************************************************
      // optimal solution time complexity O(n)
      
      /*  for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
    }
    int largest=arr[0];
    int S_largest=-1;
    for(int i=0;i<arr.length;i++){
       if(arr[i]>largest){
        S_largest = largest;
        largest=arr[i];
       }
       else if (arr[i]<largest && arr[i]>S_largest) {
        S_largest=arr[i];
       }
    }
     System.out.println("Largest Element = " + largest);
     System.out.println("second largest element= "+S_largest);
     */

    //  int second_largest=arr[0];
    //  for(int i=0;i<arr.length;i++){
    //    if(arr[i]>second_largest && arr[i]!=largest){
    //    second_largest = arr[i];
    //    }
    // }
    // System.out.println("second largest element= "+second_largest);

    int largest=Integer.MIN_VALUE;
    int second_largest=Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
        if(arr[i]>largest){
            second_largest=largest;
            largest=arr[i];
        }
        if(arr[i]>second_largest&&arr[i]!=largest){
            second_largest=arr[i];
        }
    }
    System.out.println("largest elemnt "+largest);
    System.out.println("second largest element "+second_largest);

}
}
