public class stringprob10 {
    static char firstnonrepeating(String str){
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            int count=0;
            for(int j=0;j<str.length();j++){
                if(str.charAt(j)==ch){
                    count++;
                }
            }
            if (count==1) {
                return ch;
        }
    }
      return '\0';
}
public static void main(String[] args) {
    String str="hamish";
    System.out.println(firstnonrepeating(str));
}
}
