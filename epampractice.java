import java.util.Scanner;
public class epampractice {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int N=sc.nextInt();
        int K=sc.nextInt();
        int[]arr=new int[N];
        for(int i=0;i<N;i++){
            arr[i]=sc.nextInt();
        }
        int left=0;
        int zerocount=0;
        int maxlength=0;
        for(int right=0;right<N;right++){
            if(arr[right]==0){
                zerocount++;
            }
            while(zerocount>K){
                if(arr[left]==0){
                    zerocount--;
                }
                left++;
            }
            int length=right-left+1;
            maxlength=Math.max(maxlength, length);
        }
        System.out.println("longest consecutive days="+maxlength);
    }
}
