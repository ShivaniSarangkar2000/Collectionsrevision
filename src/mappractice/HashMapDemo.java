package mappractice;

//Map -- key-value pair, Unique key, One value per key
//HashMap - No Order, implementation class
//extends Map.
//extends AbstractMap<K,V> implements Map<K,V>, Cloneable, Serializable


//HashMap -- Unordered, Allows null keys and values
//Not Synchronized -- not thread safe
//performance - O(1) - get , put

import java.util.*;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1,"Shivani"); //O(1)
        map.put(2,"Prashanth");
        map.put(3,"Vipul");

       // Allows null keys and values
        //map.put(null,"priya");
        //map.put(null,"ram");

        //map.put(2,"Prashanth");
        //map.put(2,"Mehul");


        System.out.println(map); //{1=Shivani, 2=Prashanth, 3=Vipul}

        //Access
        System.out.println(map.get(3));//Vipul o(1)
        System.out.println(map.get(4));//null

        //Check present , Boolean
        System.out.println(map.containsKey(10));//false o(1)
        System.out.println(map.containsValue("Shivani"));//true o(1)

        //loop - iterate map
       //1
      System.out.println(map.keySet());//[1, 2, 3]

        //2
        Set<Integer> keys = map.keySet();
        for (int i : keys){
            System.out.print(map.get(i));
        }//Shivani Prashanth Vipul - no order

        System.out.println();

        //3
        for (int i : map.keySet()){
            System.out.println(map.get(i));
        }//Shivani Prashanth Vipul - no order

        System.out.println();

        //4

        Set<Map.Entry<Integer,String>> entries = map.entrySet();
        for (Map.Entry<Integer,String> entry: entries) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
            //1:Shivani
            //2:Prashanth
            //3:Vipul

            //Captal letters
            for (Map.Entry<Integer,String> entry1 : entries){
                entry1.setValue(entry1.getValue().toUpperCase());

            }
            System.out.println(map);//{1=SHIVANI, 2=PRASHANTH, 3=VIPUL}

        map.remove(1);
        System.out.println(map);//{2=PRASHANTH, 3=VIPUL}
        boolean res = map.remove(31, "nitin");
        System.out.println("Removed ? :"+ res); //Removed ? :false
        System.out.println(map);//{2=PRASHANTH, 3=VIPUL}

        List<Integer> list = Arrays.asList(2,12,2,34,455,55,32);
        list.contains(32); //o(n) Linear search

    }
    }
//2:05
