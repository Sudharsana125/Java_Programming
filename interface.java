import java.util.Scanner;
interface Help {
    void dohelp();


}
interface Work{
    void doWork();
}
class Robot implements Work,Help{
    Public void doWork() {
        System.out.println("Roboat will work");
    }
    public void doHelp(){
        System.out.println("Roboat will help");
    }
}
public class Main{
    public static void main(String[] args){

    }
}