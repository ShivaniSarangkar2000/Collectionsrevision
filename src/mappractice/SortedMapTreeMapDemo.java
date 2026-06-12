package mappractice;

import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapTreeMapDemo {
    public static void main(String[] args) {
        SortedMap<Integer,String> map = new TreeMap<>((a,b) -> b-a);//descending order

        map.put(91,"Vivek");
        map.put(99,"Shubham");
        map.put(78,"Mohit");
        map.put(77,"Shivani");

        //map.put(null,"Vipul");NullPointerException

        System.out.println(map.get(77));; //log (n) Shivani
        System.out.println(map.containsKey(1));; // log (n) false
        System.out.println(map.containsValue("Priya"));; //  false O(n) values are not sorted fo full travesal linear time complexity

        System.out.println(map);//{77=Shivani, 78=Mohit, 91=Vivek, 99=Shubham}

        System.out.println(map.firstKey());//77
        System.out.println(map.lastKey());//99
        System.out.println(map.headMap(91));//exclude 91 {77=Shivani, 78=Mohit}
        System.out.println(map.tailMap(91));//include 91 {91=Vivek, 99=Shubham}
        System.out.println(map.subMap(91,77));//{91=Vivek, 78=Mohit} will excluse to key 77
        //((a,b) -> b-a);//descending order
        //{99=Shubham, 91=Vivek, 78=Mohit, 77=Shivani}
        //99
        //77
        //{99=Shubham}
        //{91=Vivek, 78=Mohit, 77=Shivani}
    }
}
