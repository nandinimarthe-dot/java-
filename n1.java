public class n1{

    n1(){
        System.out.println("no argument");
    }

    n1(String name){
        System.out.println(name);
    }AA
    n1(String name,int age){
        System.out.println(name);
        System.out.println(age);
    }

    public static void main(String []args){

        n1 s1=new n1();
        n1 s2=new n1("nandini");
        n1 s3=new n1("nandini",19);
    }
}