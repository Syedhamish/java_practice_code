public class arrayprob1 {
    public static void main(String[]args){
        int[]arr={2,3,8,6,7,5};
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        for(int i=0;i<arr.length;i++){
            if(i%2==0){
                arr[i]+=10;
            }
            else{
                arr[i]*=2;
            }
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
