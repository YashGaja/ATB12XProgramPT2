package EX_18_OOPs_Constructors;

public class Lab05_OOPs_Con {
    public static void main(String[] args)

    {
        A a1 = new A();
        System.out.println(a1);
    }
}
class A{
    A(){
        System.out.println("I want to read a CSV File");
        System.out.println("Open the page before loading the scripts");
        System.out.println("You can do anything you want to do, when the object is creted");
        //FileInputStream fileInputStream = new FileInputStream("C://a.txt");
    }
}