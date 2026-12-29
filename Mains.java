import java.util.*;
class Manager{
    String name = "Sudharsana";
    void display(){
        System.out.println("Manager handles work");
    }
}
class Employee extends Manager{
    String name = " thari";
    void display(){
        System.out.println(name);
        System.out.println("Manager's Name: " + super.name);
        super.display();
    }
}

public class Mains{
    public static void main(String[] main){
        Employee obj = new Employee();
        obj.display();

    }
}