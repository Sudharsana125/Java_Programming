import java.util.*;
public class Throws {
    Static void display() throws InputMismatchException{
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        System.out.println("The avlue is " + x);
    }
    public static void main(String[] args){
        try{
            display();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}