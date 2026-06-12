package setpractice;

import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

public class CopyOnWriteArraySetDemo {
    public static void main(String[] args) {
       //ConcurrentSkipListSet --> SkipList Data Structure
        //CopyOnArraySet --> Internal Array
        //Thread-safe
        //Copy-On-Write mechanism
        //Unique elements no duplicates
        //Iterations Do Not Reflect Modifications
        //memory consumption if more write
        // use it when Read intensive  and write less
        //to iterate - stability

        /// //CopyOnWriteArraySet////

        CopyOnWriteArraySet<Integer> copyOnWriteSet = new CopyOnWriteArraySet<>();
        ConcurrentSkipListSet<Integer> concurrentSkipListSet= new ConcurrentSkipListSet<>();


        for (int i = 1; i<=5; i++){
            copyOnWriteSet.add(i);
            concurrentSkipListSet.add(i);
        }
        System.out.println("Initial CopyOnWriteArraySet: " + copyOnWriteSet);
        //Initial CopyOnWriteArraySet: [1, 2, 3, 4, 5]
        System.out.println("Initial CopyOnWriteArrayList: " + concurrentSkipListSet);
        //Initial CopyOnWriteArrayList: [1, 2, 3, 4, 5]


        System.out.println("\nIterating and modifying CopyOnWriteArraySet : " );
        for (Integer num : copyOnWriteSet ) {
            System.out.println("Reading from copyOnWriteSet: " + num);
            //Attempting to modify the set during iteration
            copyOnWriteSet.add(6);
        }
        //Iterating and modifying CopyOnWriteArraySet :
        //Reading from copyOnWriteSet: 1
        //Reading from copyOnWriteSet: 2
        //Reading from copyOnWriteSet: 3
        //Reading from copyOnWriteSet: 4
        //Reading from copyOnWriteSet: 5

        System.out.println("After reading and adding 6  CopyOnWriteArraySet: " + copyOnWriteSet);
        //After reading and adding  CopyOnWriteArraySet: [1, 2, 3, 4, 5, 6]
        //This is consistency
    }
}
