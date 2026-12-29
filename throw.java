import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        try{
            int age = in.nextInt();
            if(age < 0){
                throw new InputMismatchException("Invalid Age");
            }
            System.out.println("Age is: " + age);
        }
        catch(Exception e){
            System.out.println("Exception:" + e);
        }
        finnally {
            System.out.println("Code finished");
        }
    }
}