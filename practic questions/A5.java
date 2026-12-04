public class A5{
    int length;
    int bredth;

    void display(){
        int perameter=2*(length+bredth);
        int are=length*bredth;
        System.out.println("perameter:"+perameter);
        System.out.println("are:"+are);

    }
    public static void main(String[] args) {
        
        A5 s1=new A5();
        s1.length=10;
        s1.bredth=5;

        s1.display();
    }
}