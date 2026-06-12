package listpractice;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>(); //Stack extends Vector
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        System.out.println(stack);//[1, 2, 3, 4, 5]

        Integer removedElement = stack.pop();//5
        System.out.println(stack);//[1, 2, 3, 4]

        Integer peek = stack.peek();
        System.out.println(peek);//4

        System.out.println(stack);//[1, 2, 3, 4]

        System.out.println(stack.empty());//false - only empty

        System.out.println(stack.capacity());//10

        System.out.println(stack.size());//4

        int search = stack.search(3);//1-Based indexing , counting from top
        //4
        //3
        //2
        //1
        System.out.println(search);//2


        //LinkedList as Stack ? can , better for single threaded environment
        //LL in java is doubly linked list so we have pointer to the tail/last
        LinkedList<Integer> linkedList = new LinkedList<>();
        //Doubly-linked list implementation of the List and Deque interfaces.
        linkedList.addLast(1);
        linkedList.addLast(2);
        linkedList.addLast(3);
        System.out.println(linkedList);//[1, 2, 3]
        System.out.println(linkedList.getLast());;//peek - 3
        linkedList.removeLast();//pop - 3
        System.out.println(linkedList);//[1, 2]
        System.out.println(linkedList.size());//2
        System.out.println(linkedList.isEmpty()); //here isEmpty - false
        System.out.println(linkedList.indexOf(2));//1

        //ArrayList as Stack ? --> can but not a good practice
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(1);//push
        arrayList.add(2);
        arrayList.add(3);
        System.out.println(arrayList);//[1, 2, 3]
        System.out.println(arrayList.get(arrayList.size() - 1)); // peek -  3
        System.out.println(arrayList.remove(arrayList.size() - 1));//pop - 3
        System.out.println(arrayList);//[1, 2]



    }
}

