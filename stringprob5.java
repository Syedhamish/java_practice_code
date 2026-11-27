public class stringprob5 {
    static int countvowel(String str){
        int count=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                count++;
            }
        }
        return count;
    }
    //reverse string through new string
    static String reverse(String str){
        String reverse="";
        for(int i=str.length()-1;i>=0;i--){
            char ch=str.charAt(i);
            reverse+=ch;
        }
        return reverse;
    }
    static boolean ispalindrome(String str){
        String orignial=str;
        String reverse=reverse(orignial);
        for(int i=0;i<orignial.length();i++){
        char ch=orignial.charAt(i);
        char ch2=reverse.charAt(i);
        if(ch!=ch2){
            return false;
        }
        }
        return true;
    }
    public static void main(String[] args) {
        String str="noon";
        System.out.println(countvowel(str));
        System.out.println("reverse string "+reverse(str));
        System.out.println("check palindrome : "+ispalindrome(str));
    }
}
