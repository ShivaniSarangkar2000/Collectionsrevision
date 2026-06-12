package queuepractice;

public class ConcurrentLinkedQueue {

    //TaskSubmissionSystem
    //Do not run this for so much time as it has infinite while loop

    //10.
    // 1. ConcurrentLinkedQueue

    //Non-blocking thread safe queue, access queue
    //An implementation of the Queue interface that supports lock-free, thread-safe operations

    //BlockingQueue
    //put put -- no
    //put take --no
    //ConcurrentLinkedQueue - simultaneously
    //high throughput
    //put put -- yes
    //put take -- yes

    //add and poll methods are there.
    //compare and swap technique

    private static java.util.concurrent.ConcurrentLinkedQueue<String> taskQueue = new java.util.concurrent.ConcurrentLinkedQueue<>();

    public static void main(String[] args) {

        Thread producer = new Thread(() -> {
            while (true) {
                try {
                    taskQueue.add("Task " + System.currentTimeMillis());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        Thread consumer = new Thread(() -> {
            while (true) {
                try {
                    String task = taskQueue.poll();
                    System.out.println("Processing: " + task);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        producer.start();
        consumer.start();

        //Processing: Task 1776782358350
        //Processing: Task 1776782358350
        //Processing: Task 1776782358351
        //Processing: Task 1776782358352
        //Processing: Task 1776782358352
        //Processing: Task 1776782358359
    }
}
