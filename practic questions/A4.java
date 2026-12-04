public class A4{
    String Acountholder;
    int balance;

    void display(){
        System.out.println("Acountholder:"+Acountholder);
        System.out.println("balance:"+balance);
    }

    public static void main(String[] args) {
        A4 s1=new A4();
        s1.Acountholder="rahul";
        s1.balance=2000;

        s1.display();
    }
}