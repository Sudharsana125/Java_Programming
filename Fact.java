import java.util.Scanner;
public class Fact{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int result = 1;
        while(num > 0){
            result = result * num;
            num = num - 1;
        }
        System.out.println("The fact of num is" + result);
        
    }
}