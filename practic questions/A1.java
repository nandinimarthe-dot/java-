public class A1{
    String name;
    int age;
    String course;

void display(){
    System.out.println("Student name:"+name);
    System.out.println("Age:"+age);
    System.out.println("Course:"+course);
}
public static void main(String[] args) {
    A1 s1=new A1();
    s1.name="rahul";
    s1.age=20;
    s1.course="BCA";

    s1.display();
}}