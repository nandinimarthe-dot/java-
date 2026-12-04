public class khushi{
    String name;
    int age;

    khushi( String n,int a){
        name=n;
        age=a;
    }

    void display(){
        System.out.println("name "+name);
        System.out.println("age "+age);
    }

    public static void main(String[]args){

        khushi k1=new khushi("nandini ",19);
        khushi k2=new khushi("shahil ",20);

        k1.display();
        k2.display();
    }

}