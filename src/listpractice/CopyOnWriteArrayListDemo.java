package listpractice;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayListDemo {
    public static void main(String[] args) {
        CopyOnWriteArrayList<Integer> list = new CopyOnWriteArrayList<>();

//        "copy on Write" means that whenever a write operation
//        like adding or removing an element
//        instead of directly modifying the existing list
//        a new copy of the list is created, and the modification is applied to that copy
//        This ensures that other threads reading the list while it's being modified are unaffected.
//
//        Read Operation : fast and direct, since they happen on a stable list without interference from modifications.
//        Write Operation : A new copy of list is created for every modification.
//                            The reference to the list is then updated so that subsequent reads use this new list.
//
//            Notepad => Notepad Copy
//            new copy of list will be created when modifications then the reference of list will be given to the modified list.
//
//            Use when --
//            read intensive means read more
//            and write less

          /*
        List<String> shoppingList = new ArrayList<>();
        shoppingList.add("Milk");
        shoppingList.add("Eggs");
        shoppingList.add("Bread");
        System.out.println("Initial shoppinh List : " + shoppingList);

        for(String item : shoppingList){
            System.out.println(item);
            //Try to modify the list while reading
            if(item.equals("Eggs")){//reading
                shoppingList.add("Butter");// and modifying  are not on same time
                System.out.println("Added Butter while reading.");
            }
        }
        System.out.println("Updated Shopping list: " + shoppingList);

        //ConcurrentModificationException with following op
        //Initial shoppinh List : [Milk, Eggs, Bread]
        //Milk
        //Eggs
        //Added Butter while reading.
        //Updated Shopping list: [Milk, Eggs, Bread, Butter]
*/

        // Using CopyOnWriteArrayList<>()
        List<String> shoppingList = new CopyOnWriteArrayList<>();
        shoppingList.add("Milk");
        shoppingList.add("Eggs");
        shoppingList.add("Bread");
        System.out.println("Initial shoppinh List : " + shoppingList);

        for(String item : shoppingList){
            System.out.println(item);
            //Try to modify the list while reading
            if(item.equals("Eggs")){//reading original list
                shoppingList.add("Butter");// and modifying on same time on another copy
                System.out.println("Added Butter while reading.");
            }
        }
        System.out.println("Updated Shopping list: " + shoppingList);

        //Milk
        //Eggs
        //Added Butter while reading.
        //Bread
        //Updated Shopping list: [Milk, Eggs, Bread, Butter]

        //old = new

    }
}
