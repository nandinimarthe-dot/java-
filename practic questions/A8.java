public class A8{
    String product;
    int price;
    int quantity;

    void display(){
        int totalbill=price*quantity;
        System.out.println("product :"+product);
        System.out.println("totalbill:"+totalbill);

    }
    public static void main(String[] args) {
        A8 s1=new A8();
        s1.product="laptop";
        s1.price=50000;
        s1.quantity=2;

        s1.display();
    }
}