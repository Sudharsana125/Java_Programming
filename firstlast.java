import java.util.Scanner;
public class firstlast{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int last = num % 10;

        int first = num ;
        while(first >  10){
            first = first / 10;
        }
        System.out.println(last + first);
        
    }
}