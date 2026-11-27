import java.util.*;
public class sorting1 {
    static void bubblesort(int[]arr){
        boolean swapped=false;
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    swapped=true;
                }
            }
            if(!swapped){
                break;
            }
        }
        for(int sort:arr){
            System.out.println(sort+" ");
        }
    }
    public static void main(String[]args){
        int[]arr={5,4,3,2,1};
        bubblesort(arr);
    }
}
