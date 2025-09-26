import java.util.HashMap;
import java.util.Map;

public class Student extends Instructor{
        int age;
        String name;

        static String address;


        void display(){
            System.out.println("My name is " + this.name + ". I am "  + this.age + " years old");
        }

        void sayHello(String name){
            //System.out.println(address);
            System.out.println(this.name + " says hello to " + name);
        }

//        public static void hi(String age1){
//            age=age1;
//            System.out.println(name);
//        }


        public static void main(String[] args) {
            Student s1 = new Student();
            s1.age = 10;
            s1.name = "A";
//            s1.display();
//            Student s2 = s1;
//
//            //String address1 = Student.address;
//            //System.out.println(address);
//            s2.age = 20;
//            s2.name = "B";
//
//            //swap(s1, s2);
//            s2.display();
//            s1.display();
            Student s2 = new Student();

            Student temp = s1;
            s1 = s2;
            s2 = temp;

            s2.display();
        }




        private static void swap(Student s1, Student s2) {
            Student tage = s1;
            s1 = s2;
            s2 = tage;

            System.out.println(s1);
            System.out.println(s2);
//            String tname = s1.name;
//            s1.name = s2.name;
//            s2.name = tname;


//            Instructor i = new Student();
        }



}
