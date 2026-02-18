package EX_27_Framework.List;

import java.util.Vector;


public class Lab65_Vector {
    public static void main(String[] args) {
        Vector v = new Vector(); // Array

        v.add("yash");
        v.add("Amit");
        v.add("karan");
        System.out.println(v);
        v.remove("Amit");
        System.out.println(v);
        System.out.println(v.contains("karan"));
    }
}
