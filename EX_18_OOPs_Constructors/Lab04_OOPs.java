package EX_18_OOPs_Constructors;

public class Lab04_OOPs {
    public static void main(String [] args){
        Baby b1 = new Baby(); // object
        new Baby(); //object
        new Baby(); //object
        Baby b2;    //ref. object




    }

}
class Baby{
    String name;

    //Default constructor also called
    Baby(){
        System.out.println("I am called, Object is created!");
    }
}