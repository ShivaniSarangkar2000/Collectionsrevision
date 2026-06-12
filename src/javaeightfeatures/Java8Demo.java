package javaeightfeatures;


import java.util.Arrays;
import java.util.List;
import java.util.function.*;
import java.util.stream.Collectors;

public class Java8Demo {
    public static void main(String[] args) {
        // Streams

        // Java 8 --> minimal code, functional programing
        // Java 8 --> lambda expression, Streams, Date & Time API

        // lambda expression
        // lambda expression is an anonymous function ( no name, no return type, no access modifier )

        //Functional interface -- only one abstract method - run()

//        Thread t1 = new Thread( new Task());
//        t1.start();

        Thread t1 = new Thread(() -> {
            System.out.println("Hello");  //hello
        });
        t1.start();


        MathOperation sumOperation = (a, b) -> a + b;
        MathOperation subtractOperation = (a, b) -> a - b;
        int res = sumOperation.operate(1, 2);
        System.out.println(res);//3

        // Predicate --> Functional interface ( Boolean valued function )
        //boolean test(T t);
        Predicate<Integer> isEven = x -> x % 2 == 0;
        System.out.println(isEven.test(4));//true

        Predicate<String> isWordStartingWithA = x -> x.toLowerCase().startsWith("a");
        Predicate<String> isWordEndingWithT = x -> x.toLowerCase().endsWith("t");
        Predicate<String> and = isWordStartingWithA.and(isWordEndingWithT);
        System.out.println(and.test("Akshay"));//false


        // Function --> work for you
        //R apply(T t);

        Function<Integer, Integer> doubleIt = x -> 2 * x;
        Function<Integer, Integer> tripleIt = x -> 3 * x;

        System.out.println(doubleIt.andThen(tripleIt).apply(20));//120
        System.out.println(tripleIt.andThen(doubleIt).apply(20));//120
        System.out.println(doubleIt.compose(tripleIt).apply(20));//120

        System.out.println(doubleIt.apply(100));//200

        Function<Integer, Integer> identity = Function.identity();
        Integer res2 = identity.apply(5);
        System.out.println(res2);

        Function<String ,String> str = Function.identity();
        String res3 = str.apply("Shivani");
        System.out.println(res3);//Shivani

        System.out.println(Function.identity().apply("Just Kidding"));
        //Just Kidding

        // Consumer -- Functional Interface
        //void accept(T t); -- only take parameter not return

        Consumer<Integer> print = x -> System.out.println(x);
        print.accept(51);//51

        Consumer<String> printy = y -> System.out.println(y);
        printy.accept("RURU");//RURU


        List<Integer> list = Arrays.asList(1, 2, 3);
        Consumer<List<Integer>> printList = x -> {
            for (int i : x) {
                System.out.println(i);
            }
        };
        printList.accept(list);// 1 2 3

        // Supplier
        Supplier<String> giveHelloWorld = () -> "Hello String";
        System.out.println(giveHelloWorld.get()); //Hello String

        Supplier<Integer> giveInt = () -> 3107;
        System.out.println(giveInt.get()); //3107

        // combined example
        Predicate<Integer> predicate = x -> x % 2 == 0;
        Function<Integer, Integer> function = x -> x * x;
        Consumer<Integer> consumer = x -> System.out.println(x);//true
        Supplier<Integer> supplier = () -> 100;

        if (predicate.test(supplier.get())) {
            consumer.accept(function.apply(supplier.get()));
        }

        // BiPredicate, BiConsumer, BiFunction
        BiPredicate<Integer, Integer> isSumEven = (x, y) -> (x + y) % 2 == 0;
        System.out.println(isSumEven.test(5, 5));
        BiConsumer<Integer, String> biConsumer = (x, y) -> {
            System.out.println(x);
            System.out.println(y);
        };
        BiFunction<String, String, Integer> biFunction = (x, y) -> (x + y).length();
        System.out.println(biFunction.apply("a", "bc"));

        // UnaryOperator, BinaryOperator
        UnaryOperator<Integer> doubler = x -> 2 * x;
        BinaryOperator<Integer> adder = (x, y) -> x + y;

        // Method reference --> use method without invoking & in place of lambda expression
        List<String> students = Arrays.asList("Ram", "Shyam", "Ghanshyam");
        students.forEach(x -> System.out.println(x));
        students.forEach(System.out::println);

        // Constructor reference
        List<String> names = Arrays.asList("A", "B", "C");
        List<MobilePhone> mobilePhoneList = names.stream().map(MobilePhone::new).collect(Collectors.toList());
    }
}


//class Task implements Runnable{
//
//    @Override
//    public void run() {
//        System.out.println("Hello");
//    }
//}
class MobilePhone {
    String name;

    public MobilePhone(String name) {
        this.name = name;
    }
}

@FunctionalInterface
interface MathOperation {
    int operate(int a, int b);
}