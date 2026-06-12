package listpractice;

import java.util.Arrays;
import java.util.LinkedList;

//In java there is doubly linkedList
//Data and
//Pointer = next and previous

public class LinkedListTest {
    public static void main(String[] args) {
        LinkedList<Integer> LinkedList = new LinkedList<>();//we can write List here but then we will
        //not be able to access all the LinkedList methods
        LinkedList.add(1);
        LinkedList.add(2);
        LinkedList.add(3);

        System.out.println(LinkedList);//[1, 2, 3]

        System.out.println(LinkedList.get(2));//3 //0(n) traversing from head , need loop

        LinkedList.addLast(4);//No shifting so O(1)
        LinkedList.addFirst(0);//No shifting so O(1)

        System.out.println(LinkedList.getFirst());//0
        System.out.println(LinkedList.getLast());//4
        System.out.println(LinkedList.getClass());//LinkedList

        System.out.println(LinkedList);//[0, 1, 2, 3, 4]

        LinkedList.remove(4);
        System.out.println(LinkedList);//[0, 1, 2, 3]

        LinkedList.remove(1);
        System.out.println(LinkedList);//[0, 2, 3]

        LinkedList.removeFirst();
        System.out.println(LinkedList);//[2, 3]

        LinkedList.removeLast();
       System.out.println(LinkedList);//[2]

        LinkedList.remove();//empty list
        System.out.println(LinkedList);//[]
//removeFirstOccureance, removeLaststOccurrence

        //Using predicate
        //removeIf
        LinkedList.add(1);
        LinkedList.add(2);
        LinkedList.add(2,10);
        LinkedList.add(3);
        System.out.println(LinkedList);//[1, 2, 10, 3]

        LinkedList.removeIf(x -> x%2==0);//removes even numbers
        System.out.println(LinkedList);//[1, 3]

        // removeAll(collection)
        LinkedList<String> animals = new LinkedList<>(Arrays.asList("Cat","Dog","Elephant"));
        LinkedList<String> animalsToRemove = new LinkedList<>(Arrays.asList("Dog","Lion"));
        animals.removeAll(animalsToRemove);
        System.out.println(animals);//[Cat, Elephant]
        //This method is also present in ArrayList

    }
}
