package EX_19_OOPs_Part2.encap;

public class LabVWO {
    public static void main (String [] args ){
        VWOLogin vwologin = new VWOLogin ("admin","pass123");
        System.out.println(vwologin.password);
        vwologin.password= "345";
        System.out.println(vwologin.password);

        GoodVWOLogin vwoLogin1 = new GoodVWOLogin("admin","pwd123");
        // System.out.println(vwologin1.password);
        System.out.println(vwoLogin1.getUsername());
        System.out.println(vwoLogin1.getPassword());

        vwoLogin1.setUsername("yash");
        System.out.println(vwoLogin1.getUsername());
        vwoLogin1.setPassword("yashask@!@3",true);
        System.out.println(vwoLogin1.getPassword());

    }
}

class VWOLogin{
    public String username;
    public String password;

    public VWOLogin(String username, String password){
        this.username = username;
        this.password = password;

    }
}

class GoodVWOLogin{
    private String username;
    private String password;

    public GoodVWOLogin(String usr, String pwd){
        this.username = username;
        this.password = password;

    }
    public String getPassword(){
        return password;

    }

    public void setPassword(String password,boolean isAdmin){
        if(isAdmin){
            this.password = password;
        }else {
            System.out.println("Not allowed Set the password, Not Admin!");

        }
    }

    public String getUsername(){
        return username;
    }
    public void setUsername(String username){
        this.username =username;
    }
}