package mappractice;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache<k,v> extends LinkedHashMap<k,v> {

    private int capacity;

    public LRUCache(int capacity){
        super(capacity,0.75f,true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<k, v> eldest) {
       // return super.removeEldestEntry(eldest);
        return size() > capacity;
    }

    public static void main(String[] args) {
        LRUCache<String,Integer> studentMap = new LRUCache<>(3);

        studentMap.put("Bob",99);
        studentMap.put("Alice",89);
        studentMap.put("Ram",91);

        //{Alice=89, Ram=91, Vipul=89}
        studentMap.get("Bob");// //{Ram=91, Bob=99, Vipul=89}
        studentMap.put("Bob",100);//{Ram=91, Bob=100, Vipul=89}
        studentMap.put("Vipul",89);

        System.out.println(studentMap);//before overriding - {Alice=89, Ram=91, Vipul=89, Bob=99}

        //After overriding - removeEldestEntry method
        //{Alice=89, Ram=91, Vipul=89}

        //{Ram=91, Bob=100, Vipul=89}

    }
}

