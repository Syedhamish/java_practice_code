import java.util.*;
public class hasmapprob1 {
    public static void main(String[] args) {
        HashMap<String,Integer>marks=new HashMap<>();
        marks.put("ayush",90);
        // marks.put("hamish",40);
        // marks.put("danish",70);
        // System.out.println(marks);
        // System.out.println(marks.get("hamish"));
        // System.out.println(marks.containsKey("apple"));
        // marks.remove("danish");
        // System.out.println(marks);
        // marks.replace("hamish", 40, 99);
        // System.out.println(marks.size());
        // System.out.println(marks.keySet());
        // if(marks.containsKey("hamish")){
        //     System.out.println("key is present in the marks");
        // }
        // else{
        //     System.out.println("not present in the map");
        // }
        String str="apple";
        HashMap<Character,Integer>freq=new HashMap<>();
        for(char ch:str.toCharArray()){
            freq.put(ch,freq.getOrDefault(ch,0)+1);
        }
        for(char ch : freq.keySet()){ 
            System.out.println(ch + " = " + freq.get(ch));
        }

    }

}
