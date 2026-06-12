package mappractice;

import java.util.HashMap;
import java.util.Hashtable;

public class HashTableDemo {
    public static void main(String[] args) {

       // HashTable is Synchronized. Thread -safe
        //No null key or null value
        //Legacy class now replaced by ConcurrentHashMap
        //slower than HashMap
        //Only LinkedList is used in case of collision
        //All methods are synchronized including get(read)
        //This is also a limitation so we use ConcurrentHashMap


        Hashtable<Integer,String> hashtable = new Hashtable<>();
        hashtable.put(1,"Apple");
        hashtable.put(2,"Banana");
        hashtable.put(3,"Cherry");
        System.out.println(hashtable); //{3=Cherry, 2=Banana, 1=Apple} insertion order  not maintained not sorted also
        System.out.println("Value for key 2 : " + hashtable.get(2));//Value for key 2 : Banana
        System.out.println("Does key 3 exist? " + hashtable.containsKey(3)); //true
        hashtable.remove(1);
        System.out.println( "After removing key 1 " + hashtable);//After removing key 1 {3=Cherry, 2=Banana}


       // hashtable.put(null,"value"); // throws NullPointerException
        // hashtable.put(4,null);// throws NullPointerException

        //Concurrency Example

//        HashMap<Integer,String> map1 = new HashMap<>();
//        Thread thread1 = new Thread(() -> {
//            for (int i = 0; i < 1000; i++){
//                map1.put(i,"Thread1");
//            }
//        });
//        Thread thread2 = new Thread(() -> {
//            for (int i = 1000; i < 2000; i++){
//                map1.put(i,"Thread2");
//            }
//        });
//
//        thread1.start();
//        thread2.start();
//        try{
//            thread1.join();
//            thread2.join();
//
//        } catch (InterruptedException e){
//            e.printStackTrace();
//        }
//        System.out.println("Final size of HashMap : " + map1.size());
        //Final size of HashMap : 1669
        //Final size of HashMap : 1931
        //HashMap is not Thread-safe

        //Now using thread safe - HashTable

        Hashtable<Integer,String> map1 = new Hashtable<>();
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++){
                map1.put(i,"Thread1");
            }
        });
        Thread thread2 = new Thread(() -> {
            for (int i = 1000; i < 2000; i++){
                map1.put(i,"Thread2");
            }
        });

        thread1.start();
        thread2.start();
        try{
            thread1.join();
            thread2.join();

        } catch (InterruptedException e){
            e.printStackTrace();
        }
        System.out.println("Final size of HashMap : " + map1.size());
        //Final size of HashMap : 2000 EVERYTIME

    }
}
