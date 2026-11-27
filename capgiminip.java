public class capgiminip {
    // static boolean ispalindrome(String s){
    //     String ch=s.toLowerCase();
    //     int left=0;
    //     int right=ch.length()-1;
    //     while(left<right){
    //         if(ch.charAt(left)!=ch.charAt(right)){
    //             return false;
    //         }
    //         left++;
    //         right--;
    //     }
    //     return true;
    // }

    public boolean ispalindrome(int num){
        if(num<0||(num%10==0&&num!=0)){
            return false;
        }
        int reversenum=0;
        int originalnum=num;
        while(num>0){
            int lastdigit=num%10;
            reversenum=(reversenum*10)+lastdigit;
            num=num/10;
        }
        return originalnum==reversenum;
    }
    // public static void fibonacci(int n){
    //     if(n<=0){
    //         System.out.println ("enter positive integer");
    //         return;
    //     }
    //     int a=0;
    //     int b=1;
    //     for(int i=0;i<n;i++){
    //         System.out.print(a+" ");
    //         int current=a+b;
    //         a=b;
    //         b=current;
    //     }
    //     System.out.println();
    // }
    public static int fibonaccisum(int n){
        if(n<=0){
            System.out.println ("enter positive integer");
            return 0;
        }
        if(n==1){
            return 1;
        }
        int a=0;
        int b=1;

        int sum=0;
        for(int i=1;i<=n;i++){
            sum+=a;
            int current=a+b;
            a=b;
            b=current;
        }
        return sum;
    }

    public static void main(String[] args) {
        String s="aaabaa";
        //System.out.println(ispalindrome(s));
        //fibonacci(5);
        System.out.println(fibonaccisum(5));
        int[]arr={1,9,2,3,4,5,8};
        int largest=Integer.MIN_VALUE;
        int secondlargest=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                secondlargest=largest;
                largest=arr[i];
            }
            if(arr[i]>secondlargest&&arr[i]!=largest){
                secondlargest=arr[i];
            }
        }
        System.out.println("largest element "+largest);
        System.out.println("second largest element "+secondlargest);
    }
}
