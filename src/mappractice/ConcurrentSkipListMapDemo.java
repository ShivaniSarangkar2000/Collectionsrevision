package mappractice;

import java.util.concurrent.ConcurrentSkipListMap;

public class ConcurrentSkipListMapDemo {
    public static void main(String[] args) {
        ConcurrentSkipListMap<String,Integer> map = new ConcurrentSkipListMap<>();
        map.put("Apple",2);
        System.out.println(map);// {Apple=2}

        //Sorted Map + Thread safe
        //Concurrent , Synchronized
        //Layers
        //Fast Access
        //Used in Multithreaded Environment
        //extends AbstractMap , implements ConcurrentMap and NavigableMap
        // So we can use all method of these classes
        //It is a concurrent version of TreeMap.
    }
}
