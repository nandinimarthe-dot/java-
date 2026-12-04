public class A3{
    String name;
    int basicsalary;
    int bonus;

    void display(){
        int totalsalary=basicsalary+bonus;
        System.out.println("Employe:"+name);
        System.out.println("totalsaray:"+totalsalary);
    }
    public static void main(String[] args) {
        A3 s1=new A3();
        s1.name="Amit";
        s1.basicsalary=25000;
        s1.bonus=5000;

        s1.display();
    }
}