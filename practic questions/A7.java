public class A7{
    int radius;

    void display(){
        double area=3.14*radius*radius;
        double Circumference =2*3.14*radius;
        System.out.println("area:"+area);
        System.out.println("Circumference: "+Circumference );
    }
    public static void main(String[] args) {
        A7 s1=new A7();
        s1.radius=7;

        s1.display();
    }
}