package queuepractice;

import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueueDemo {
    public static void main(String[] args) {

        //2. PriorityQueue - not thread safe

        //part of the Queue interface
        // orders elements based on their natural ordering (for primitive lowest first)
        // custom comparator for customized ordering not sorting
        //does not allow null elements
        PriorityQueue<Integer> pq = new PriorityQueue<>((x,y) -> x - y);//y-x for desc
        pq.add(15);
        pq.add(10);
        pq.add(30);
        pq.add(5);
        System.out.println(pq);//[5, 10, 30, 15] not sorted

        //we don't want sorting we want top element

        // System.out.println(pq.peek());//5
       // System.out.println(pq.remove());//5
        //System.out.println(pq.peek());//10
        while (!pq.isEmpty()){
            System.out.println(pq.poll());// 5 10 15 30

        }

        //internal working
        //PriorityQueue is implemented as a min-heap by default(for natural ordering)

        //to reverse
        //PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());


    }
}
