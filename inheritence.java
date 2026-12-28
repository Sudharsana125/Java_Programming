class Calculations {
    void check() {
        System.out.println("Check calculations here ");
    }
}
public class inheritence extends Calculations {
    void add (int a,int b){
        System.out.println(a + b);
    }
    public static void main(String[] args){
        inheritence cl = new inheritence();
        cl.add(2,5);
        cl.check();
    }
}