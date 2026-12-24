public class conscopy {
    String name;
    int reg;

    conscopy (String name, int reg){
        this.name = name;
        this.reg = reg;
    }
    conscopy(){

    }
    public static void main(String[] args){
        conscopy s1 = new conscopy("Subash", 12);
        conscopy s2 = new conscopy();
        s2.name = s1.name;
        System.out.println(s2.name + " " + s2.reg);
    }

}