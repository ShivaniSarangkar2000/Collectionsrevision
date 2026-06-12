package listpractice;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Vector;

/*synchrnized
dynamic array
thread safe
legacy class
Resizing = doubles the size when capacity exceeded default 10
Random Access- similar to Arrays and ArrayList
 */
public class VectorDemo {
    public static void main(String[] args) {
    //Constructors in Vector
        //Constructor 1 - default with capacity 10
       // Vector<Integer> vector = new Vector<>();

        // Constructor 2 - with initial capacity
        //Vector<Integer> vector = new Vector<>(5);

        //Constructor 3 - with initial capacity   and  capacity increment
        Vector<Integer> vector = new Vector<>(5,3);
        vector.add(1);
        vector.add(2);
        vector.add(3);
        vector.add(4);
        vector.add(5);
        System.out.println(vector.capacity());//5
        vector.add(6);
        System.out.println(vector.capacity());//5+3 = 8
        vector.add(3);
        vector.add(4);
        System.out.println(vector.capacity());//8
        vector.add(5);
        System.out.println(vector.capacity());//8+3 = 11

        //Constructor 3 - Vector(Collection <? extends E>c)
        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);

       // Vector<Integer> vector1 = new Vector<>(Arrays.asList(2,3,4));

        Vector<Integer> vector1 = new Vector<>(linkedList);
        System.out.println(vector1);//[1, 2, 3]

        for(int i =0; i < vector1.size(); i++){
            System.out.println(vector1.get(i)); //1 2 3
        }
        //Methods in Vector
        /*
        vector.add(1);
        vector.add(4,10);
        vector.get(0);
        vector.set(4,11);
        vector.remove(10);
        vector.remove(vector1);
        vector.size();
        vector.isEmpty();
        vector.contains(3);
        vector.clear();

         */

    }
}
