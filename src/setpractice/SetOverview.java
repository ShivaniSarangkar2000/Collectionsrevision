package setpractice;

import java.util.*;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ConcurrentSkipListSet;

public class SetOverview {
    public static void main(String[] args) {
        //Set is a collection that cannot contain duplicate elements
        //Based on HashMap principles
        //Faster operations

        //Map --> HashMap, LinkedHashMap, TreeMap, EnumMap
        //Set --> HashSet, LinkedHashSet, TreeSet, EnumSet


        //Map<Integer,String> map = new HashMap<>();
        //Set<Integer> integers = map.keySet();//keys of Map is a Set only - unique

        //1. HashSet
        Set<Integer> set = new HashSet<>();
        //method are same as list
        set.add(12);
        set.add(1);
        set.add(1);//stores only once
        set.add(67);
        System.out.println(set);//[1, 67, 12] - unordered

        //2. LinkedHashSet
        Set<Integer> set1 = new LinkedHashSet<>();
        set1.add(12);
        set1.add(1);
        set1.add(67);
        System.out.println(set1);//[12, 1, 67] -- Ordered as inserted/added

        //3. TreeSet
        // Set<Integer> set2 = new TreeSet<>();
        //TreeSet class Implements NavigableSet

        NavigableSet<Integer> set2 = new TreeSet<>();
        //We can use SortedSet reference also as NavigableSet extends SortedSet.
        set2.add(12);
        set2.add(1);
        set2.add(67);
        System.out.println(set2);//[1, 12, 67] Sorted collection

        System.out.println(set2.higher(12));//67

        //Can use loop also
        for (int i : set2) {
            System.out.print(i + " ");//1 12 67
        }

        System.out.println(set2.contains(12));//true

        System.out.println(set1.remove(1));//true
        System.out.println(set1.remove(1));//false

        System.out.println(set1);//[12, 67]


        System.out.println("clearing set1");
        set1.clear();
        System.out.println(set1.isEmpty());//true
        System.out.println(set1);//[]

        System.out.println(set2);//[1, 12, 67]


        //As set1 is empty loop will not run
        for (int i : set) {
            System.out.print(i + " ");//1 67 12
        }

        //EnumSet is same as EnumMap

        //All these are not Threadsafe

        //Collections is a static class.


        //For Thread Safety
        //Collections.synchronizedMap()
        Set<Integer> integers = Collections.synchronizedSet(set);
        System.out.println(integers);//[1, 67, 12]

        //set - not synchronized , integers - synchronized
        //external synchronization, wrapped in synchronizes block

        //Don't Use Collections.synchronizedSet()
        //All operations are blocked , no performance

        //ConcurrentSkipListSet<Integer> set3  =  new ConcurrentSkipListSet<>();
        //NavigableSet<Integer> set3  =  new ConcurrentSkipListSet<>();
        //Implements NavigableSet

        //But recommended is
        Set<Integer> set3 = new ConcurrentSkipListSet<>();//Builtin thread safety
        //Not external

        // Set<Integer> syncSet = Collections.synchronizedSet(new TreeSet<>());
        //synchronized (syncSet){
        //   for (Integer i : syncSet){
        //safe iteration
        //     System.out.println(i); - NOT RECOMMENDED

        //Unmodifiable set as map
        Set<Integer> integers1 = Set.of(1, 2, 3);//Returns an unmodifiable set

        //We can store more than 10 values in set unlike map

        // Collections.unmodifiableSet(integers1);


    }
        }
