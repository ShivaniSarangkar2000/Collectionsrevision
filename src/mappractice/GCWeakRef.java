package mappractice;

import java.lang.ref.WeakReference;
import java.util.Map;

//Example of garbage collection with weak reference

public class GCWeakRef {
    public static void main(String[] args) {

        WeakReference<Phone1> phone1WeakReference = new WeakReference<>(new Phone1("Nokia","1100"));

        System.out.println(phone1WeakReference.get());//Phone{brand='1100', model='Nokia'}

        System.gc(); //JVM Will destroy the memory so null
        try {
            Thread.sleep(10000);
        } catch (Exception ignored) {
        }

        System.out.println(phone1WeakReference.get());//After 10 sec   --> Phone{brand='1100', model='Nokia'}

        //JVM is Not removing the reference so we can use System.gc() manually to remove memory/ref
        //JVM Will destroy the memory

        // System.out.println(phone1WeakReference.get()); -->  null
    }

}
class Phone1 {

    String brand;
    String model;

    public Phone1(String model, String brand) {
        this.model = model;
        this.brand = brand;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}