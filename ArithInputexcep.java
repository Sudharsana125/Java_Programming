import java.util.*;
public class ArithInputexcep{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        try{
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.println("The number is " +  a / b);

        }
        catch(ArithmeticException a){
            System.out.println("Exception occurs:" + a);
        }
        catch(InputMismatchException e){
            System.out.println("Exceotion occurs:" + e);
        }
        catch(Exception e){
            System.out.println("Exception already occured" + e);
        }
    }
}