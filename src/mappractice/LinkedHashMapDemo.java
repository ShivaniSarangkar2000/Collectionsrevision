package mappractice;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapDemo {
    public static void main(String[] args) {
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>(11,0.3f,true);
        //this will preserve insertion order but hashmap wil not preserve insertion order
        //double linked list Along with array like HashMap
        //slower compare to  hashmap // more  memory
        //time complexity - o(1)

        linkedHashMap.put("Orange" , 10);
        linkedHashMap.put("Apple" ,20);
        linkedHashMap.put("Guava" ,13);

        linkedHashMap.get("Apple");//access order  - at last
        linkedHashMap.get("Orange");//Guava: 13  Apple: 20  Orange: 10

        //use case : caching (access order : true)
        //cache eviction strategy - remove least recently used



        //iterate map
        for (Map.Entry<String,Integer> entry : linkedHashMap.entrySet()){
            System.out.println(entry.getKey() + ": " + entry.getValue()); //Orange: 10 Apple: 20 Guava: 13
        }

        HashMap<String ,Integer> hashMap = new HashMap<>();
        LinkedHashMap linkedHashMap1 = new LinkedHashMap<>(hashMap);

        hashMap.put("Shubham",91);
        hashMap.put("Bob",80);
        hashMap.put("Akshit", 78);

        Integer res = hashMap.getOrDefault("Shivani",0);
        System.out.println(res); //if shubham - present so 91 , if not present Shivani then

        Integer res1 = hashMap.putIfAbsent("Shubham",92);
        System.out.println(res1);//91

        hashMap.putIfAbsent("Shubham",92);//already present so no change
        System.out.println(hashMap);//{Bob=80, Shubham=91, Akshit=78}

        hashMap.putIfAbsent("Shubha",100);//
        System.out.println(hashMap);//{Bob=80, Shubha=100, Shubham=91, Akshit=78}

        hashMap.put("Shubham",92);//will replace 91 with 92
        System.out.println(hashMap);//{Bob=80, Shubha=100, Shubham=92, Akshit=78}

    }
}
