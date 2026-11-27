import java.util.Scanner;
public class loops1{
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the value of n");
        int n = sc.nextInt();
        // for(int i=1; i<=n;i++){
        //     System.out.println("hamish");
        // }
        // if (n%2==0) {
        //     System.out.println("number is even");
        // } else {
            
        // }
        
        // System.out.println("table of "+n);
        // for(int i=n;i<=50;i+=n){
        //       System.out.println(i);
        // }
        // System.out.println("AP QUESTION print 2,5,8,11....");
        // for(int i=1;i<=3*n+1;i+=3){
        //     System.out.println(i);
        // }
        /*int a=2;
        int d=3;
        for(int i=1;i<=n;i++){
            System.out.println(a+" ");
            a+=d;
        }
        */
       int a=1;
       int r=2;
       for(int i=1;i<=n;i++){
System.out.println(a+" ");
a*=r;
       }
    }
}
