import java.util.Scanner;
public class break_ques {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int higes_factor=1;
        for(int i=n-1;i>=1;i--){
            if(n%i==0){
                higes_factor=i;
                break;
            }
        }
        System.out.println(higes_factor);
    }
}
