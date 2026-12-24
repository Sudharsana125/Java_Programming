
public class cons {
    String name;
    int reg;
    String dept;

    cons(String name, int reg, String dept) {
        this.name  = name;
        this.reg = reg;
        this.dept = dept;

        System.out.println(this.name);

    }

   
    public static void main(String[] args) {

        cons n0 = new cons("sudha", 11, "CSBS");

        cons n1 = new cons("lakshu", 12, "CSE");

        cons n2 = new cons("Suba", 14, "IT");

        System.out.println(n0.name + " " + n1.reg + " " + n2.dept);

    }
}
