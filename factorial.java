import java.util.Scanner;
public class factorial {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the factorial number");
        int n= sc.nextInt();
        int fact=1;
        int i=1;
        while(i<=n){
            System.out.print(i+" ");
            fact *= i;
            i++;
        }
        System.out.println(fact);
    }
}
