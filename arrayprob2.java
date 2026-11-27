import java.util.Scanner;
public class arrayprob2 {
    public static void main(String[] args){
        int[]arr={22 ,11 ,2 ,3 ,4};
         boolean found = false;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter search element");
        int n=sc.nextInt();
    for(int i=0;i<arr.length;i++){
        if(arr[i]==n){
            System.out.println("element present in index "+i);
            found=true;
            break;
        }
    }
    if (!found) {
        System.out.println("element not found");
    }
}
}
