package EX_19_OOPs_Part2.encap;

public class Lab_08

{
    public static void main(String[] args){
        ICICIBank amit = new ICICIBank("Amit",1000);
        System.out.println(amit.getBal());

        boolean isCashier = false;
        amit.setBal(1000, isCashier);
        System.out.println(amit.getBal());
        System.out.println(amit.bank_name);
    }
}

class ICICIBank{

    // ## ENCAPSULATION
    //- Encapsulation is a fundamental conept in objet orinted programming (OOPs)
    //- Building of data and method that operate on that data within a single unit.
    //- Data members should be private in nature.
    //- Methods with getter and setter only, you can access the data members / attributes.

    private String name;
    private long bal;
    public String bank_name= "ICICI";

    public ICICIBank(String name, long bal){
        this.name = name;
        this.bal = bal;

    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public long getBal(){
        return bal;
    }

    public void setBal(long bal, boolean isCashier){
        if (isCashier){
            this.bal = bal;
        }else{
            System.out.println("not allowed to change the bal");
        }
    }
}
