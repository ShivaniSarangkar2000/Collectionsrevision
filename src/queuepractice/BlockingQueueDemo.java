package queuepractice;

import java.util.Comparator;
import java.util.concurrent.*;

class Producer implements Runnable{
    private BlockingQueue<Integer> queue;
    private int value=0;

    public Producer(BlockingQueue<Integer> queue){
        this.queue = queue;
    }

    @Override
    public void run() {
        while (true){
            try {
                System.out.println("Producer produced : " + value);
                queue.put(value++);
                Thread.sleep(1000);
            } catch (Exception e) {
                Thread.currentThread().interrupt();
                System.out.println("Producer interrupted ");
            }
        }
    }
}

class Consumer implements Runnable{
    private BlockingQueue<Integer> queue;

    public Consumer(BlockingQueue<Integer> queue){
        this.queue = queue;
    }

    @Override
    public void run() {
        while (true){
            try {
                Integer value = queue.take();
                System.out.println("Consumer consumed : " + value);
                Thread.sleep(2000);
            } catch (Exception e) {
                Thread.currentThread().interrupt();
                System.out.println("Consumer interrupted ");
            }
        }
    }
}

public class BlockingQueueDemo {
    public static void main(String[] args) {

        //5
        // 1. ArrayBlockingQueue -thread-safe
        // thread-safe queue
        // wait for queue to become non-empty / wait for space
        //multithreaded environment
        // simplify concurrency problems like producer-consumer
        // standard queue --> immediately
        // empty --> remove ( no waiting )
        // full --> add ( no waiting )
        // Blocking queue
        // put -->  Blocks if the queue is full until space becomes available
        // take --> Blocks if the queue is empty until an element becomes available
        // offer --> Waits for space to become available, up to the specified time out

        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);
        // A bounded, blocking queue backed by circular array
        // low memory overhead
        // uses a single lock for both enqueue and dequeue operations
        // more threads --> problem
        Thread producer = new Thread(new Producer(queue));
        Thread consumer = new Thread(new Consumer(queue));
        producer.start();
        consumer.start();

        //Producer produced : 0
        //Consumer consumed : 0
        //Producer produced : 1
        //Consumer consumed : 1
        //Producer produced : 2
        //Producer produced : 3
        //Consumer consumed : 2
        //Producer produced : 4
        //Producer produced : 5
        //Consumer consumed : 3
        //Producer produced : 6
        //Producer produced : 7


        //6
        // 2.LinkedBlockingQueue - thread-safe
        BlockingQueue<Integer> queue1 =  new LinkedBlockingQueue<>();
        // optionally bounded backed by LinkedList
        // Uses two separate locks for enqueue and dequeue operations
        // Higher concurrency between producers and consumers

    }
}
