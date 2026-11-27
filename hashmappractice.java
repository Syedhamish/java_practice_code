import java.util.*;
public class hashmappractice {
    static void frequency(int[]arr){
    HashMap<Integer,Integer>map=new HashMap<>();
    for(int num:arr){
        map.put(num,map.getOrDefault(num,0)+1);
    }
    for(int num:map.keySet()){
        System.out.println(num+" = "+map.get(num));
    }
    }
    static void frequencyinString(String s){
        HashMap<Character,Integer>maps=new HashMap<>();
        for(char ch:s.toCharArray()){
            maps.put(ch,maps.getOrDefault(ch,0)+1);
        }
        for(char ch:maps.keySet()){
            if(maps.get(ch)==1){
            System.out.println(ch+" = "+maps.get(ch));
            break;
        }
    }
    }

    static boolean angram(String s1,String s2){
        HashMap<Character,Integer>map2=new HashMap<>();
        if(s1.length()!=s2.length()){
            return false;
        }
        for(char ch:s1.toCharArray()){
            map2.put(ch,map2.getOrDefault(ch,0)+1);
        }
        for(char ch:s2.toCharArray()){
            if(!map2.containsKey(ch)){
                return false;
            }

            map2.put(ch, map2.get(ch) - 1);

            if (map2.get(ch) == 0) {
                map2.remove(ch);
            }
        }
        return map2.isEmpty();
        }
    public static void main(String[]arg){
        int[]arr={1,2,3,2,1,4,5,6,7};
        frequency(arr);
        String s="abadccb";
        frequencyinString(s);
        String s1="spoon";
        String s2="noops";
        System.out.print(angram(s1, s2));
    }
}
