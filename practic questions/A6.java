public class A6{
    String brand;
    String model;
    int price;

    void display(){
        System.out.println(brand +" "+model+"-"+price);
    }

    public static void main(String[] args) {
        A6 s1=new A6();
        s1.brand="Sumsung";
        s1.model="s24";
        s1.price=70000;

        A6 s2=new A6();
        s2.brand="apple";
        s2.model="iphone 15";
        s2.price=75000;

        A6 s3=new A6();
        s3.brand="onepluse";
        s3.model="12";
        s3.price=55000;

        s1.display();
        s2.display();
        s3.display();
    }
}