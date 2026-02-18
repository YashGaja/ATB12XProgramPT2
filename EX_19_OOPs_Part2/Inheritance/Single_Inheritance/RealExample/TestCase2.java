package EX_19_OOPs_Part2.Inheritance.Single_Inheritance.RealExample;

public class TestCase2 extends CommonTOALLTest{
    void runningTC2(){
        startBrowser();
        readExcelFile();
        readDataBaseFile();
        System.out.println("Running TC2");
        closeBrowser();
    }

}
