package listpractice;

import java.util.ArrayList;
import java.util.Vector;

public class VectorSynchEx {
    public static void main(String[] args) {

        //Vector is Synchronized hence thread safe

       Vector<Integer> list = new Vector<>();

        Thread t1 = new Thread(()->{
            for (int i = 0; i < 1000; i++) {
                list.add(i);
            }
            }) ;

        Thread t2 = new Thread( ()->{
            for (int i = 0; i < 1000; i++) {
                list.add(i);
            }
            }) ;


        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("size of list:" + list.size());//size of list:2000



        //ArrayList is not Synchronized = not thread safe
        /*

        ArrayList<Integer> list = new ArrayList<>();

        Thread t1 = new Thread(()->{
            for (int i = 0; i < 1000; i++) {
                list.add(i);
            }
        }) ;

        Thread t2 = new Thread( ()->{
            for (int i = 0; i < 1000; i++) {
                list.add(i);
            }
        }) ;


        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("size of list:" + list.size());

        //size will change
        //size of list:1537
        //size of list:1698
        //size of list:1530
        //size of list:2000


         */


    }
}