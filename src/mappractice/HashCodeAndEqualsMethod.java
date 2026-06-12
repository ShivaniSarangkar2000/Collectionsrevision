package mappractice;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class HashCodeAndEqualsMethod {
    public static void main(String[] args) {
        HashMap<Person,String> map= new HashMap<>();
        Person p1 = new Person("Alice", 1);
        Person p2 = new Person("Bob", 2);
        Person p3 = new Person("Alice", 1);

        map.put(p1,"Engineer");//Hashcode1 --> index1
        map.put(p2,"Designer");//Hashcode2 --> index2
        //map.put(p3,"Manager");//Hashcode3 --> index3 , new hashcode new index
        //map will have 3 entries
        //These p1,p2,p3 are object and related to memory so new hashcode3 and not replace

        //After overriding hashCode() and equals() methods
        map.put(p3,"Manager");//Hashcode1 --> index1 -->equals() --checks p1 equals p3 --> replace



        System.out.println("HashMap Size: " + map.size());//3 //2
        System.out.println("Value of P1: " + map.get(p1));//Engineer //Manager
        System.out.println("Value of p3: " + map.get(p3));//Manager

        System.out.println(p1);


        Map<String,Integer> map1 = new HashMap<>();
        map1.put("Shubham",90); //hashcode1 --> index1
        map1.put("Neha,",92);//hashcode2 --> index2
        map1.put("Shubham",99);//hashcode1 -->index1 --> equals() --> replace 90 with 99
        //here Shubham will generate hashcode1 only so no new entry but replace

    }
}

//IMPORTANT -- When you make any custom class, write its hashCode() and equals() method


class Person{
    private String name;
    private int id;

    public Person(String name, int id){
        this.name=name;
        this.id=id;

    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    @Override
    public int hashCode() {
       // return super.hashCode();
        return Objects.hash(name, id);
    }

    @Override
    public boolean equals(Object obj) {
       // return super.equals(obj);
        if(this == obj){
            return true;
        }
        if(obj == null){
            return false;
        }
        if (getClass() != obj.getClass()){
            return false;
        }
        Person other = (Person) obj;
        return id == other.getId() && Objects.equals(name, other.getName());

    }

    @Override
    public String toString() {
        return "id: " + id + ", name: " + name;
    } //with - id: 1, name: Alice
    //without - mappractice.Person@1b28cdfa by default toString() method
}