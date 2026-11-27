public class stringprob12 {
    static String removeduplicate(String str){
       String result="";
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            boolean found=false;
            for(int j=0;j<result.length();j++){
                if(result.charAt(j)==ch){
                    found=true;
                    break;
                }
            }
            if(!found){
                result=result+ch;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        String str="hahmish";
        System.out.println(removeduplicate(str));
    }
}
