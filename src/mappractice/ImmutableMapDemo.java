package mappractice;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ImmutableMapDemo {
    public static void main(String[] args) {
        //Not add,removed,modify once initiated
        Map<String,Integer> map1 = new HashMap<>();
        map1.put("A",1);
        map1.put("B",2);
        System.out.println(map1);//{A=1, B=2}

        Map<String, Integer> map2 = Collections.unmodifiableMap(map1);
        System.out.println(map2);//{A=1, B=2}
       // map2.put("C",3);//UnsupportedOperationException
        //2 views get created
        //So it is possible  that by mistake we can add
       // map1.put("Akshit",50);
       // System.out.println(map1);//{A=1, B=2, Akshit=50}
        //To avoid this mess  we can use Map.of() .

        Map<String, Integer> map3 = Map.of("Shivani", 99, "Priya", 103);
       // map3.put("Param",100);//UnsupportedOperationException
        //This method Map.of() can only store 10 key-value pairs
        System.out.println("map3 "+map3);//{Priya=103, Shivani=99}

        //To store more than 10 kay-value pairs
        Map<String, Integer> map4 = Map.ofEntries(Map.entry("Monika", 98), Map.entry("Diya", 80));
        //Can store as much entries we want.
        System.out.println(map4);//{Diya=80, Monika=98}

        //Sorted entries


    }
}
