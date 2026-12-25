import java.util.Scanner;
public class evenodd {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int original = n;
        int result = 0;
        while (n>0){
            int digit = n % 10;
            result = result * 10  + digit;
            n = n /10;

        }
        if(original == result) {
            System.out.println("is palindrome");
        }
        else {
            System.out.println("no palindrome");
        }
    }
}