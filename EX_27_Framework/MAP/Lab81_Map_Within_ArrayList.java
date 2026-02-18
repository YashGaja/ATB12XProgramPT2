package EX_27_Framework.MAP;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Lab81_Map_Within_ArrayList {
    public static void main(String[] args) {

        HashMap<String,String> student1 = new HashMap();
        student1.put("name","yash");
        student1.put("roll","1");
        student1.put("phone","96543210");
        System.out.println(student1);



        HashMap<String,String> student2 = new HashMap();
        student2.put("name","karan");
        student2.put("roll","2");
        student2.put("phone","65432356");
        System.out.println(student2);


        List students = new ArrayList();
        students.add(student1);
        students.add(student2);
        System.out.println(students);

        // List of Map
        // [{phone=96543210, name=yash, roll=1}, {phone=65432356, name=karan, roll=2}]

        // JSON
        // [{"phone":96543210, "name":yash, "roll":1}, {"phone":65432356, "name":karan, "roll":2}]







    }
}
