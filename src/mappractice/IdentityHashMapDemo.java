package mappractice;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public class IdentityHashMapDemo {
    public static void main(String[] args) {
        String key1 = new String("key");//diff hashcode in identity
        String key2 = new String("key");// diff hashcode in identity


        System.out.println(key1.hashCode());//106079 //content
        System.out.println(key2.hashCode());//106079 same


        //imp
        System.out.println(System.identityHashCode(key1));//1705736037 /memory address
        System.out.println(System.identityHashCode(key2));//455659002 different

        //if hashcode is same then == operator will check address of both keys
        // diff -- new entry and  if same  then replace

        Map<String,Integer> map = new IdentityHashMap<>();
        //hashcode and equals ------ HasMap
        //chahe aapke class me hascode ho ya na ho IdentityHashMap me to
        // object ka hashcode hi chalega.
        //identity hascode and  == ------ IdentityHashMap ....new keyword

        map.put(key1,1);//key 1
        map.put(key2,2);//key 2
        //String pool , index, hashcode(Object class) -- memory address

        System.out.println(key1.equals(key2));//true
        //equals method

        System.out.println(map);//{key=2} replacing 1 with 2
        //hascode diff means index in bucket is also diff hence map.size() is 2

        System.out.println(map.size());//1 for Map 2 for IdentityHashMap.
    }
}
