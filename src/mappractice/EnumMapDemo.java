package mappractice;

import java.util.EnumMap;
import java.util.Map;

public class EnumMapDemo {
    public static void main(String[] args) {
        Map<Day,String> map = new EnumMap<>(Day.class);
        //array of size same as enum
        //Constructor enum name .class
        //No hashing
        //Ordinal/index is used
        //[_,Gym,_,_] if TUESDAY for get check index then enum
        //Faster than HashMap
        //Memory efficient
        //Directly implements Map interface
        map.put(Day.TUESDAY,"Gym");
        map.put(Day.MONDAY,"Office");
        map.put(Day.FRIDAY,"Walk");
        System.out.println(map);// order maintained as per emun
        // {MONDAY=Office, TUESDAY=Gym, FRIDAY=Walk}
        System.out.println(Day.FRIDAY.ordinal());//ordinal means index //4

    }
}
enum Day{
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY,SATURDAY,SUNDAY
}
//key - arrays as its Data Structure