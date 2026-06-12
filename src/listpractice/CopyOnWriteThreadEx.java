package listpractice;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteThreadEx {
    public static void main(String[] args) {

        //Example with thread -- ArrayList<>()
        /*
        List<String> sharedList = new ArrayList<>();
        sharedList.add("Item1");
        sharedList.add("Item2");
        sharedList.add("Item3");
        Thread readerThread = new Thread(() -> {
            try {
                while (true) {
                    //Iterate through the list
                    for (String item : sharedList) {
                        System.out.println("Readng item: " + item);
                        Thread.sleep(100);//small delay to simulate work

                    }
                }
            } catch (Exception e) {
                System.out.println("Exception in reader thread: " + e);
            }
                });
        Thread writerThread = new Thread(() -> {
        try {
            Thread.sleep(500);//Delay to allow reading to start
            sharedList.add("Item4");
            System.out.println("Added Item4 to the list.");

            Thread.sleep(500);
            sharedList.remove("Item1");
            System.out.println("Removed Item1 from the list.");
                } catch (InterruptedException e) {
            e.printStackTrace();
        }
        });
        readerThread.start();
        writerThread.start();
            }
        }
*/

//output
//Readng item: Item1
//Readng item: Item2
//Readng item: Item3
//Readng item: Item1
//Readng item: Item2
//Added Item4 to the list.
//Exception in reader thread: java.util.ConcurrentModificationException
//Removed Item1 from the list.

//Example with thread -- CopyOnWriteArrayList<>()
List<String> sharedList = new CopyOnWriteArrayList<>();
        sharedList.add("Item1");
        sharedList.add("Item2");
        sharedList.add("Item3");
Thread readerThread = new Thread(() -> {
    try {
        while (true) {
            //Iterate through the list
            for (String item : sharedList) {
                System.out.println("Readng item: " + item);
                Thread.sleep(100);//small delay to simulate work

            }
        }
    } catch (Exception e) {
        System.out.println("Exception in reader thread: " + e);
    }
});
Thread writerThread = new Thread(() -> {
    try {
        Thread.sleep(500);//Delay to allow reading to start
        sharedList.add("Item4");
        System.out.println("Added Item4 to the list.");

        Thread.sleep(500);
        sharedList.remove("Item1");
        System.out.println("Removed Item1 from the list.");
    } catch (InterruptedException e) {
        e.printStackTrace();
    }
});
        readerThread.start();
        writerThread.start();
            }
                    }
                    //output
//Readng item: Item1
//Readng item: Item2
//Readng item: Item3
//Readng item: Item1
//Readng item: Item2
//Added Item4 to the list.
//Readng item: Item3
//Readng item: Item1
//Readng item: Item2
//Readng item: Item3
//Readng item: Item4
//Removed Item1 from the list.
//Readng item: Item2
//Readng item: Item3
//Readng item: Item4
//Readng item: Item2
//Readng item: Item3
//and so on - no exception