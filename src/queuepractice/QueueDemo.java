package queuepractice;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class QueueDemo {
    public static void main(String[] args) {

        //1. LinkedList - not thread safe

        //LinkedList can act as stack - LIFO Last in First Out
//        LinkedList<Integer> list = new LinkedList<>();
//        list.addFirst(3);//PUSH
//        list.addFirst(2);
//        list.addFirst(69);
//        System.out.println(list); //[69, 2, 3]
//        list.removeFirst();//POP  - 69
//        System.out.println(list); //[2, 3]

        //LinkedList can act as queue - FIFO - First In Last Out
//        LinkedList<Integer> list1 = new LinkedList<>();
//        list1.addLast(1);//enqueue
//        list1.addLast(2);
//        list1.addLast(3);
//        System.out.println(list1); //[1, 2, 3]
//        list1.removeFirst();//1 dequeue
//        System.out.println(list1);//[2, 3]
//
//        System.out.println(list1.peek());//2
//        System.out.println(list1.getFirst());//2


        //To reduce complexity addFirst(), addLast() in LinkedList java introduced Queue

   //     Queue<Integer> list3 = new LinkedList<>();
//        list3.add(1);//enqueue
//        list3.add(2);//enqueue
//        list3.add(3);//enqueue
//        System.out.println(list3); //[1, 2, 3]
//        //Integer i = list3.remove();
//        list3.remove();//1 dequeue
//        System.out.println(list3);//[2, 3]
//        System.out.println(list3.peek());//2

        Queue<Integer> queue1 = new LinkedList<>();
        queue1.add(1);
        System.out.println(queue1.size());//1

        System.out.println(queue1.remove());//(throws NoSuchElementException if empty) //1
        System.out.println(queue1.poll());//null //better

        //System.out.println(list.element());//(throws NoSuchElementException if empty)
        System.out.println(queue1.peek());//null

        Queue<Integer> queue2 = new ArrayBlockingQueue<>(2);
        queue2.add(1);
        queue2.offer(2);

        //queue2.add(3);// throws IllegalStateException: Queue full
        System.out.println(queue2.offer(3));//false

    }
}
