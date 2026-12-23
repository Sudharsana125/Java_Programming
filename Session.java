import java.util.Scanner;
class staf {
    void teachmethod(){
        System.out.println("Representing the teaching method");
    }
}
class dept {
    void testmethod(){
        System.out.println("This rep the test method");
    }
}
public class Session {
    void apti(){
        System.out.println("This session is an aptitude");

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Session obj = new Session();
        obj.apti();
        staf st = new staf();
        st.teachmethod();
        dept dt = new dept();
        dt.testmethod();
    }
}