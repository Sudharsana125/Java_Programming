import java.util.Scanner;
public class Automorphic{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int Square = num * num;

        int last = Square % 100;

        if(last == num){
            System.out.println("is auto");
        }
        else{
            System.out.println("no auto");
        }

    }
}