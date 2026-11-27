import java.util.*;

public class prac {
    static int[] merge(int[]arr1,int[]arr2){
        int n=arr1.length;
        int m=arr2.length;
        int i=0;
        int j=0;
        int[]result=new int[n+m];
        int k=0;
        while(i<n&&j<m){
            if(arr1[i]<arr2[j]){
                result[k]=arr1[i];
                i++;
            }else{
                result[k]=arr2[j];
                j++;
            }
            k++;
        }
        //copy remaining elemengt
        while(i<n){
            result[k]=arr1[i];
            i++;
            k++;
        }
        while(j<m){
            result[k]=arr2[j];
            j++;
            k++;
        }
        return result;
    }
    
    static int k_largest(int[]arr,int k){
        PriorityQueue<Integer>pq=new PriorityQueue<>();
        for(int num:arr){
            pq.add(num);
            if(pq.size()>k){
                pq.poll();
            }
        }
        return pq.peek();
    }
    static void element(int[]arr){
        int largest=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        int third=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                third=second;
                second=largest;
                largest=arr[i];
            }
            if(arr[i]>second&&arr[i]!=largest){
                third=second;
                second=arr[i];
            }
            if(arr[i]>third&&arr[i]!=second&&arr[i]!=largest){
                third=arr[i];
            }
            System.out.println(largest);
            System.out.println(second);
            System.out.println(third);
        }
    }
    public static void main (String[]args){
       int[]arr1={1,3,5,14};
       int []arr2={2,4,6,8,10,12};
       System.out.println(Arrays.toString(merge(arr1, arr2)));

       int[]arr={2,9,4,7,1,6};
       int k=3;
       System.out.println(k_largest(arr,k ));
    }
}