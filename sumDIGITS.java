import java.util.Scanner;
public class sumDIGITS {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the digits");
        int n= sc.nextInt();
        while(n!=0){
            int lastdigit=n%10;
             System.out.print(lastdigit);
            n/=10;
        }
    }
}
