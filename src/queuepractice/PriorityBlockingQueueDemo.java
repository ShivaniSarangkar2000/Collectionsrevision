package queuepractice;

import java.util.Comparator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

public class PriorityBlockingQueueDemo {
    public static void main(String[] args) {

        //7
        // 3. PriorityBlockingQueue - thread-safe

        BlockingQueue<String> queue = new PriorityBlockingQueue<>(11,Comparator.reverseOrder());
        // unbounded
        //default initial capacity is 11.
        // Binary Heap as array and can grow dynamically
        // Head is based on their natural ordering or a provided Comparator like priority queue
        // put won't block
        queue.add("apple");
        queue.add("Mango");
        queue.add("cherry");
        System.out.println(queue);//[apple, banana, cherry] - as inserted
        // Comparator.reverseOrder() // reversed //[cherry, Mango, apple]
    }
}
