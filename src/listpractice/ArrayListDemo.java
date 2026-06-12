package listpractice;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.lang.reflect.Field;
import java.util.*;

public class ArrayListDemo {
    public static void main(String[] args) throws Exception {

        // ArrayList
        ArrayList<String> list = new ArrayList<>();
//To add the element in the list
        list.add("Java");
        list.add("Spring");
        list.add("Hibernate");

        for(String s : list){
            System.out.println(s); //Java Spring Hibernate
        }

        ArrayList<Integer> l1 = new ArrayList<>();
        l1.add(1);
        l1.add(5);
        l1.add(80);
//index based access

        System.out.println(l1.get(2)); //80

  //size

        System.out.println(l1.size());  //3. because 0 , 1, and 2

        //for loop -- size and get method
        //we can write loops as same as in the arrays
        for (int i=0; i < l1.size(); i++ ){
            System.out.println(l1.get(i)); //1 5 80
        }//here i is pointer which is pointing to the location

        //we can iterate over the collection itself
        //using for each loop
        for (int x : l1 ){ //here x is element not the pointer
            System.out.print(x + " "); //1 5 80
        }
   //To check the element is present in the list or not
        System.out.println();
        System.out.println(l1.contains(5)); //True
        System.out.println(l1.contains(50)); //False

//To remove the element from the list
        l1.remove(2);
        for (int x : l1 ){ //here x is element not the pointer
            System.out.print(x + " "); //1 5 8
        }
        System.out.println();
        l1.add(80);


//To insert element in between the list
        l1.add(2,50);

        for (int x : l1 ){
            System.out.print(x + " "); //1 5 50 80
        }
        System.out.println();

//To replace the element
        l1.set(3,50); //it will set 50 at index 3 ie 4rth element 80 will be replaced
        System.out.println(l1);//because it convert using tiString method
//Capacity and size
        System.out.println("hi");
        ArrayList<Integer> list2 = new ArrayList<>(1000);

        System.out.println(list2.size()); //0

        list2.add(10);
        System.out.println(list2.size()); //1
        System.out.println(list2.get(0)); //10

//imp example
        ArrayList<Integer> list3 = new ArrayList<>(11);
        list3.add(1);
        list3.add(1);
        list3.add(1);
        list3.add(1);
        list3.add(1);
        list3.add(1);
        list3.add(1);
        list3.add(1);
        list3.add(1);
        list3.add(1);
        list3.add(1);//11

        Field field = ArrayList.class.getDeclaredField("elementData");
        field.setAccessible(true);
        Object [] elementData = (Object[]) field.get(list3);

        System.out.println("ArrayList Capacity:" + elementData.length );//11

        list3.add(1);

        elementData = (Object[]) field.get(list3);
        System.out.println("ArrayList Capacity:" + elementData.length );//16

        list3.remove(2);

        elementData = (Object[]) field.get(list3);
        System.out.println("ArrayList Capacity:" + elementData.length );//16

        list3.remove(2);
        list3.remove(2);
        list3.remove(2);
        list3.remove(2);
        list3.remove(2);
        list3.remove(2);
        list3.remove(2);

        elementData = (Object[]) field.get(list3);
        System.out.println("ArrayList Capacity:" + elementData.length );//16

        list3.trimToSize();

        elementData = (Object[]) field.get(list3);
        System.out.println("ArrayList Capacity:" + elementData.length );//4


        //Creating List
//type 1
        ArrayList<String> list4= new ArrayList<>();
        System.out.println(list4.getClass().getName()); //java.util.ArrayList

//type 2
        //here we cant take Arraylist
        //ArrayList<String> list5 = Arrays.asList("Monday","Tuesday"); //incompatible types
        List<String> list5 = Arrays.asList("Monday","Tuesday");
        System.out.println(list5.getClass().getName()); //java.util.Arrays$ArrayList

       // list5.add("Wednesday");//exception
        //fixed size so we cant add or remove only replace
        list5.set(1,"Wednesday");
        System.out.println(list5);//[Monday, Wednesday]
        System.out.println(list5.get(1)); //Wednesday

     //type 3

     String[] array = {"Apple", "Banana", "Cherry"};
     List<String> list6 = Arrays.asList(array);
     System.out.println(list6.getClass().getName()); //java.util.Arrays$ArrayList

    //type 4
        List<Integer> list7 = List.of(1, 2, 3, 4); //List.of  is JAVA9 method
      //  list7.set(1,33); //exception
        // we cant modify this list , cant add, remove or set

        //type 5

        List<String> list8 = new ArrayList<>(list6);// we can give capacity or a collection in this constructor
        list8.add("Mango");
        System.out.println(list8);//[Apple, Banana, Cherry, Mango]


        //Adding Elements
        ArrayList<Integer> list9= new ArrayList<>();
        list9.add(1);
        list9.add(2);
        list9.add(3);
        list9.add(0,0);
       // System.out.println(list9); //[0, 1, 2, 3]

        //List.of  is JAVA9 method
        List<Integer> list10 = List.of(4, 5, 6, 7, 8, 9);//unmodifiable

        list9.addAll(list10);
        System.out.println(list9);//[0, 1, 2, 3, 4, 5, 6, 7, 8, 9]
       // list10.addAll(list10); exception

//        String fruit = list6.get(0);
//        System.out.println(fruit); //Apple

        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Banana");
        fruits.add("Date");

        fruits.remove("Apple"); //object

        System.out.println(fruits); //[Apple, Banana, Cherry, Banana, Date]

        //important
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);

      //  numbers.remove(1); //2 will be removed //index
       // System.out.println(numbers); //[1, 3]

        numbers.remove(Integer.valueOf(1)); // converting into Wrapper class
        System.out.println(numbers);//[2, 3]

        Object[] array1 = numbers.toArray();
        System.out.println(array1);//[Ljava.lang.Object;@15aeb7ab

        Integer[] array2 = numbers.toArray(new Integer[0]);
        /* new int array of size 0
        * if there is String then (new String [0])
        * if Student then (new Student[0])
        * */
        System.out.println(array2);//[Ljava.lang.Integer;@7b23ec81

        numbers.add(5);
        numbers.add(4);
       // Collections.sort(numbers);
        System.out.println(numbers);//[2, 3, 4, 5]
        //[2, 3, 5, 4]
        numbers.sort(null);
        System.out.println(numbers);//[2, 3, 4, 5]


    }
}
