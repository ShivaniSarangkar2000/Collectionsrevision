package listpractice;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

class Student implements Comparable<Student>{

    private String name;
    private double gpa;

    //Constructor, getters , setters

    public Student(String name, Double gpa){
        this.name = name;
        this.gpa = gpa;
    }
    public String getName(){
        return name;
    }
    public double getGpa(){
        return gpa;
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student  = (Student) o;
        return Double.compare(gpa, student.gpa) == 0 && Objects.equals(name,student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name,gpa);
    }

    @Override
    public int compareTo(Student o){
    return  Double.compare(o.getGpa(),this.getGpa());//Sort gpa in descending order
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", gpa=" + gpa +
                '}';
    }
}

public class StudentDemo {

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Charlie", 3.5));
        students.add(new Student("Bob", 3.7));
        students.add(new Student("Alice", 3.5));
        students.add(new Student("Akshit", 3.9));

       // students.sort(null);//exception because it does not what what is its natural ordering

        //Akshit Bob
        //3.9 3.5

        //students.sort((a,b) -> (int) (b.getGpa() -a.getGpa()));//Alice:3.5 Bob:3.7 Charlie:3.5 Akshit:3.9 as it is
        //becuase of double into int casting, fraction is becoming 0.

        //Using method reference, comparing method
       Comparator<Student> comparator = Comparator.comparing(Student::getGpa).reversed().thenComparing(Student::getName);//method reference  classname::method
//        students.sort(comparator);// asc - Charlie:3.5 Alice:3.5 Bob:3.7 Akshit:3.9
        //.reversed() - Akshit:3.9 Bob:3.7 Charlie:3.5 Alice:3.5
        //.thenComparing(practice.Student::getName) - Akshit:3.9 Bob:3.7 Alice:3.5 Charlie:3.5

/*
            //custom sorting logic
        students.sort((o1, o2) -> {
            if (o2.getGpa() - o1.getGpa() >0){
                return 1;

            } else if (o2.getGpa() -o1.getGpa() <0) {
                return -1;

            } else {
        //Alice  //Charlie
               return o1.getName().compareTo(o2.getName());//String method //Akshit:3.9 Bob:3.7 Alice:3.5 Charlie:3.5
            //o1=o2= in dictionary then 0
             //o1 first then o2 positive
             //o2 first then o1  negative
             //A first then C so negative  but c is coming later so positive  - o1 first then o2
                //it is comparing lexiographically
                //so ans is same as comparator -Akshit:3.9 Bob:3.7 Alice:3.5 Charlie:3.5

                //if ulta
               // return o2.getName().compareTo(o1.getName()); //Akshit:3.9 Bob:3.7 Charlie:3.5 Alice:3.5
            }
      });//Akshit:3.9 Bob:3.7 Alice:3.5 Charlie:3.5
*/

        //Collections.sort(students, comparator);//Akshit: 3.9 Bob: 3.7 Alice: 3.5 Charlie: 3.5



        //there is no toString meth so we use loop
        for(Student s: students){
            System.out.print(s.getName() + ": " + s.getGpa() + " ");
            //Akshit:3.9 Bob:3.7 Charlie:3.5 Alice:3.5
            //after order maintainance
        }



    }
}
