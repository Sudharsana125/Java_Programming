public class collegecons {
    String name; 
    int reg; 

    collegecons(String name, int reg){
        this.name = name;
        this.reg = reg;

    }
    collegecons(collegecons s1){
        this.name = s1.name;
        
    }
    public static void main(String args[]){
        collegecons s1 = new collegecons("subash",12);
        collegecons s2 = new collegecons(s1);
        System.out.println(s2.name + " " + s1.reg);
    }
}