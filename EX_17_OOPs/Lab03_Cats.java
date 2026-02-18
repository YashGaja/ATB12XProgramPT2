package EX_17_OOPs;

public class Lab03_Cats {
    public static void main(String[] args){
        Cat c1 = new Cat();
        Cat c2 = null;
        c1.running();
        //c2.running(); //java.lang.NullPointerException (If Added)
    }
}
 class Cat{
    String name;

    void running(){
        System.out.println("Running");
    }
 }