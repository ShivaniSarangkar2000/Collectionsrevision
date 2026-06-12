package mappractice;

public class GC {

    //Example for Garbage Collection

    public static void main(String[] args) {
        Phone phone  = new Phone("Apple","16 pro max");
        //Phone{brand='16 pro max', model='Apple'}

        System.out.println(phone);

        phone = null;
        System.out.println(phone);
        //null


    }
}

class Phone{

    String brand;
    String model;

    public Phone(String model, String brand) {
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