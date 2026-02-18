package EX_17_OOPs;

import static javax.print.attribute.standard.MediaSizeName.A;

public record Lab01() {
    public static void main(String[] args){
        ATBx yash = new ATBx();
        // Class- ATBx
        // Object Ref- yash
        //Objest -> new ATBx();

        yash.name = "yash gajabhiye";
        yash.doAssignment();
        ATBx karan = new ATBx();
        karan.name = "karan Taywade";
        karan.doAssignment();
        D obRef = new D();


    }
}
