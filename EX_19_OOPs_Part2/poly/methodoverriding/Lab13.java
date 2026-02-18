package EX_19_OOPs_Part2.poly.methodoverriding;

public class Lab13 {
    public static void main(String[] args){
        Yash y = new Yash();
        y.home();
        y.p1();

        Father f1 = new Father();
        f1.home();
        f1.f1();

        Father f2 = new Yash();
        f2.home();
    }
}
