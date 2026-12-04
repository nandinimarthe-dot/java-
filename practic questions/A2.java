public class A2{
    String brand;
    String model;
    int price;

    void display(){
        System.out.println(brand+" "+model+" - "+price);
    }
public static void main(String[] args) {
    

    A2 car1=new A2();
    car1.brand="Tata";
    car1.model="nexon";
    car1.price=1200000;

    A2 car2=new A2();
    car2.brand="hyundai";
    car2.model="creta";
    car2.price=1500000;

    car1.display();
    car2.display();
}}