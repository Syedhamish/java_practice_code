import java.util.*;
public class hashsetprob1 {
    public static void main(String[] args) {
        HashSet<Integer>set=new HashSet<>();

        //add element in set
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(1);

        // size of the set
        System.out.println(set.size());
        //search
        if(set.contains(1)){
            System.out.println("set contains 1");
        }

        // remove , delete
        set.remove(1);

        if(!set.contains(1)){   // !-> it convert into true and run the line 
            System.out.println("set not contains 1");
        }

        //iterator

        Iterator it=set.iterator();
        // System.out.println(it.next());
        // System.out.println(it.next());
        if(it.hasNext()){
            System.out.println(it.next());
        }

        for(Integer num:set){
            System.out.println(num);
        }
        
    }
}
