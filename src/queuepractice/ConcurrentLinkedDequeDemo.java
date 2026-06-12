package queuepractice;

import java.util.concurrent.ConcurrentLinkedDeque;

public class ConcurrentLinkedDequeDemo {
    public static void main(String[] args) {

        //11.
        // 2. ConcurrentLinkedDeque

        // non-blocking, thread-safe double-ended queue
        // CAS -Compare and Swap

        ConcurrentLinkedDeque<String> deque = new ConcurrentLinkedDeque<>();
        deque.add("Element1");
        deque.addFirst("Element0");//double ended queue
        deque.addLast("Element2");//double ended queue

        System.out.println(deque);   //[Element0, Element1, Element2]

        String first = deque.removeFirst();
        String last = deque.removeLast();
        System.out.println(deque);//[Element1]
    }
}
