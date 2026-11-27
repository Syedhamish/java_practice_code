// public class stringprob8 {
//     public static void main(String[] args) {
//         String s="this is mango";
//         char ch='s';
//         int count=0;
//         for(int i=0;i<s.length();i++){
//             if(ch==s.charAt(i)){
//                 count++;
//             }
//         }
//         System.out.println(count);
//     }
// }
public class stringprob8 {

    public static void main(String[] args) {

        String str = "apple";

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            int count = 0;

            for (int j = 0; j < str.length(); j++) {

                if (str.charAt(j) == ch) {
                    count++;
                }

            }

            System.out.println(ch + " = " + count);
        }
    }
}
