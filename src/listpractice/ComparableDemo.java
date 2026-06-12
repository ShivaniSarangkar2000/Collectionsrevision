package listpractice;

import java.util.ArrayList;
import java.util.List;

public class ComparableDemo {

    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student("Charlie", 3.5));
        list.add(new Student("Bob", 3.7));
        list.add(new Student("Alice", 3.5));
        list.add(new Student("Akshit", 3.9));
       list.sort(null);//desc
       System.out.println(list);
       //[Student{name='Akshit', gpa=3.9}, Student{name='Bob', gpa=3.7},
        // Student{name='Charlie', gpa=3.5}, Student{name='Alice', gpa=3.5}]

//        List<Integer> numbers =new ArrayList<>();
//        numbers.add(2);
//        numbers.add(1);
//        numbers.add(99);
//        numbers.sort(null);//we are not giving comparator ; not custom logic
//        System.out.println(numbers);//[1, 2, 99] natural ordering
        //If the specified comparator is null then all elements in this list
        // must implement the Comparable interface and
        // the elements' natural ordering should be used.

        //before compareTo
        //[Student{name='Charlie', gpa=3.5}, Student{name='Bob', gpa=3.7}, Student{name='Alice', gpa=3.5}, Student{name='Akshit', gpa=3.9}]

        //After compareTo
        //[Student{name='Akshit', gpa=3.9}, Student{name='Bob', gpa=3.7}, Student{name='Charlie', gpa=3.5}, Student{name='Alice', gpa=3.5}]

    }
}
