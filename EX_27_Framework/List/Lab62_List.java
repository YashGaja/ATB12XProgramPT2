package EX_27_Framework.List;

import java.util.ArrayList;
import java.util.List;

public class Lab62_List {
    public static void main(String[] args) {
        List fruits = List.of("orange","apple","guava","mango","watermelon");
        System.out.println(fruits);

        List arrayList = new ArrayList<>();
        arrayList.add("yash");
        arrayList.add(null);
        arrayList.add("gajabhiye");
        arrayList.add("gajabhiye"); // Duplicate is allowed.
        arrayList.add(123); // Different data type is allowed.
        System.out.println(arrayList);
        System.out.println(arrayList.size());



    }
}
