package EX_19_OOPs_Part2.poly.methodoverloading;

public class Lab12_MOverloading {
    public static void main (String[] args){
        MathOperations m1 = new MathOperations();
        int r =m1.add(3,4);
        System.out.println(r);

        int r1 = m1.add(3,4,5);
        System.out.println(r1);

        double r0 = m1.add(56,34);
        System.out.println(r1);
    }
}
