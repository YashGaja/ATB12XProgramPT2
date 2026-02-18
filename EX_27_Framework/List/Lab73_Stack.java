package EX_27_Framework.List;
import java.util.Stack;
public class Lab73_Stack {
    public static void main(String[] args) {
        // Stack
        //  List In and First Out

//        Stack s = new Stack();
//        s.add("Yash");
//        s.add("Gajabhiye");
//        s.add("Karan");

        Stack s = new Stack();
        s.push("Yash");
        s.push("Gajabhiye");
        s.push("Karan");
        s.push("Karan2");
        System.out.println(s);


        System.out.println(s.size());
        System.out.println(s);
        System.out.println(s.peek());
        System.out.println(s);
        System.out.println(s.pop());
        System.out.println(s);
        System.out.println(s.size());
        System.out.println(s.empty());
        System.out.println(s.add("Snehal"));
        System.out.println(s);
        s.add("Chetan");
        s.add("Chetan");
        s.push("Vijay");
        System.out.println(s);


        System.out.println(s.get(0));
        System.out.println(s.get(1));




    }
}
