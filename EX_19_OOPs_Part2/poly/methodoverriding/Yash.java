package EX_19_OOPs_Part2.poly.methodoverriding;

public class Yash extends Father {
    void p1(){
        System.out.println("yash - y1");
    }

    @Override
    void home(){
        System.out.println("yash - 3BHK");
    }
}
