package EX_20_OOPs_Super_Abstraction;

public class Lab15 {
    public static void main(String [] args) {
        Car c1 = new Car(100);
        c1.display();

    }
}

class Vehcile{
    public int maxSpeed = 180;

    void noTest(){
        System.out.println("EmptY!");

    }

    void Vehicle(){
        System.out.println("Default Const");
    }

    void Vehicle(int a ){
        System.out.println("Param Con");
    }
    void Vehicle(int a, int b ){
        System.out.println("Param Con");
    }

    // Method Overloading - Same, same name function with different arguments.
    void message(){
        System.out.println("No Return, No Argument");
    }

    void message(int a){
        System.out.println("PC - arguemnt");
    }

    void display(){
        System.out.println("Vehicle Parent");
    }



}

class Car extends Vehcile{
    private int maxSpeed = 281;

    Car(){
        super();
    }

    void test(){}

    Car(int a){
        System.out.println("PC Car");
    }

    @Override
    void display() {
        System.out.println("Override of Car!");
        //System.out.println(super.maxSpeed);
        System.out.println(this.maxSpeed);
       // super.noTest();
        this.test();


    }
}