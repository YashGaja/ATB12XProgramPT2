package EX_25_Object;

public class Sample {

    @Override
    public String toString() {
        System.out.println("This is coming from Object? class");
        return null;
    }

//    @Override
//    public int hasCode(){
//        System.out.println("coming from the Object.");
//        return 0;
//    }

    @Override
    public boolean equals(Object obj){
        System.out.println("This is also  coming from Object class");
        return true;
    }
}
