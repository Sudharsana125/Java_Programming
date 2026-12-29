
import java.util.Scanner;
public class Nestedtry {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        try{
            int n = sc.nextInt();
            int[] arr = new int[n];
            try{
                System.out.println(arr[3]);
            }
            catch(ArrayIndexOutOfBoundsException a){
                System.out.println("Inner catch:" + a);
            }
        }
        catch(InputMismatchException m){
            System.out.println("Outer catch block:" + m);
        }
    }
}