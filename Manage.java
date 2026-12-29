class Manager{
    Manager(){
        System.out.println("Manager class const");
   }
    Manager(int salary){
    System.out.println("the salary amt " + salary);
   }
}
class Employee extends Manager{
        Employee(){
            super(100);
            System.out.println("Employee clas const");
        }
}
public class Manage{
    public static void main(String[] args){
        Employee obj = new Employee();
    }
}
