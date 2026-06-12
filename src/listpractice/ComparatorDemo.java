package listpractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class StringLengthcomparator implements Comparator<String> {

    @Override
    public int compare(String s1, String s2) {
        return s1.length() - s2.length() ;//asc [date, apple, banana]
       // return s2.length() - s1.length() ;//desc //[banana, apple, date] desc
    }
}//"ok"
//"bye" asc as it is

class MyComparator implements Comparator <Integer>{


    @Override
    public int compare(Integer o1, Integer o2) {
       // return o1 - o2; //5 3 to 3 5 asc [1, 2, 3]
        return o2 -o1;// 5 3 to 5 3 desc  [3, 2, 1]
    }
}//5 3
//3 5

public class ComparatorDemo{
    public static void main(String[] args) {


        List<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(1);
        list.add(3);

        list.sort(new MyComparator());//sort in asc order
        System.out.println(list); //[1, 2, 3] asc and [3, 2, 1] desc


        //By using Lambda expression - sorting
        /*
         list.sort((a,b) -> a - b); //ascending
        list.sort((a,b) -> b - a); //descending
         */


        List<String> words = Arrays.asList("banana", "apple", "date");
        System.out.println(words);
        words.sort(new StringLengthcomparator());
        System.out.println(words);//[date, apple, banana]
        //[banana, apple, date] desc
/*
        words.sort((a,b) -> a.length() - b.length()); //ascending
        System.out.println(words);//[date, apple, banana]
        words.sort((a,b) -> b.length() - a.length());  //descending
        System.out.println(words);//[banana, apple, date]
*/
    }
    }







