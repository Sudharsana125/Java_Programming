import java.util.Scanner;
public class neon{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int Square = num * num;
        int total = 0;
        while(Square > 0){

            int digit = Square % 10;
            total = total + digit;
            Square = Square / 10;
        }
        if(total == num){
            System.out.println("is neon");
        }
        else{
            System.out.println("no neon");
        }

    }
}