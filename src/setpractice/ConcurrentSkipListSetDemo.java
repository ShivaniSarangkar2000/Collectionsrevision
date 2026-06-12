package setpractice;

import java.util.List;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

public class ConcurrentSkipListSetDemo {
    public static void main(String[] args) {

        ////ConcurrentSkipListSet////
        //Weakly consistent
        //May  reflect may be not
        //frequent read and writes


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


        System.out.println("\nIterating and modifying ConcurrentSkipListSett : " );
        for (Integer num : concurrentSkipListSet ) {
            System.out.println("Reading from copyOnWriteSet: " + num);
            //Attempting to modify the set during iteration
           // if(num==5) {// will not print 6
                concurrentSkipListSet.add(6);
           // }
        }
        //Iterating and modifying ConcurrentSkipListSett :
        //Reading from copyOnWriteSet: 1
        //Reading from copyOnWriteSet: 2
        //Reading from copyOnWriteSet: 3
        //Reading from copyOnWriteSet: 4
        //Reading from copyOnWriteSet: 5
        //Reading from copyOnWriteSet: 6

        System.out.println("After reading and adding 6  CopyOnWriteArraySet: " + concurrentSkipListSet);
        //After reading and adding 6  CopyOnWriteArraySet: [1, 2, 3, 4, 5, 6]

        }
    }

