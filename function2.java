import java.util.Scanner;
public class function2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a= sc.nextInt();
        int b= sc.nextInt();
        int c= sc.nextInt();
        System.out.println(Math.max(c, Math.max(a, b)));
    }
}