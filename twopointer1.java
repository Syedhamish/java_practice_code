import java.util.*;
public class twopointer1 {
    static void swap(int[] arr, int i, int j) {
    int temp = arr[i];
    arr[i] = arr[j];
    arr[j] = temp;
}
static void reverse(int[]arr2){
    int i=0;
    int j=arr2.length-1;
    while(i<j){
        swap(arr2, i, j);
        i++;
        j--;
    }
}
static int[] sortssquare(int[]arr2){
    int left=0;
    int right=arr2.length-1;
    int[]ans=new int[arr2.length];
    int k=arr2.length-1;
    while(left<=right){
        if(Math.abs(arr2[left])>Math.abs(arr2[right])){
            ans[k]=arr2[left]*arr2[left];
            k--;
            left++;
        }else{
            ans[k]=arr2[right]*arr2[right];
            k--;
            right--;
        }
    }
    return ans;
}
static void oddevensort(int[]arr1){
    int n=arr1.length;
    int left=0;
    int right=n-1;
    while(left<right){
        if(arr1[left]%2==1&&arr1[right]%2==0){
            swap(arr1, left, right);
            left++;
            right--;
        }
        else if(arr1[left]%2==0){
            left++;
        }
        else if(arr1[right]%2==1){
            right--;
        }
    }
}
    static void sortzerosandones(int[]arr){
        int n=arr.length;
        int left=0;
        int right=n-1;
        while(left<right){
            if(arr[left]==1&&arr[right]==0){
                swap(arr, left, right);
                left++;
                right--;
            }
            else if (arr[left]==0){
                left++;
            }
               else if(arr[right]==1){
                    right--;
                }
    }
}
public static void main(String[] args) {
    int[]arr={0,1,0,1,1,0,1,0};
    int[]arr1={1,3,5,7,2,4,8,9};
    oddevensort(arr1);
    sortzerosandones(arr);
    //System.out.println(Arrays.toString(arr1));
    int[]arr2={-10,-4,0,1,2,5};
    int[]ans=sortssquare(arr2);
    //reverse(ans);
    System.out.println(Arrays.toString(ans));
}
}
