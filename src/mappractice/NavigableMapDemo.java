package mappractice;

import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapDemo {
    public static void main(String[] args) {
        NavigableMap<Integer,String> navigableMap = new TreeMap<>();
        navigableMap.put(1,"One");
        navigableMap.put(2,"Two");
        navigableMap.put(3,"Three");
        navigableMap.put(4,"Four");
        navigableMap.put(5,"Five");
        navigableMap.put(6,"Six");
        System.out.println(navigableMap);

        System.out.println(navigableMap.lowerKey(4));//3  greatest key strictly less than the given key
        System.out.println(navigableMap.higherKey(3));//4 least key strictly greater than the given key
        System.out.println(navigableMap.ceilingKey(5));//6 least key greater than or equal to the given key
        System.out.println(navigableMap.higherEntry(2)); //3=Three with key and value

        //to reverse it
        System.out.println(navigableMap.descendingMap());
        //{6=Six, 5=Five, 4=Four, 3=Three, 2=Two, 1=One}

    }
}
