package EX_27_Framework.SET;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;
public class Lab85_SET {
    public static void main(String[] args) {
        Set hs = new HashSet();
        Set lhs = new LinkedHashSet();
        Set ts = new TreeSet();

        hs.add("Yash");
        hs.add("Yash");
        hs.add("yash");
        hs.add("yaskar");
        System.out.println(hs);



    }
}
