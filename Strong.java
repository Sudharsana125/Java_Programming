import java.util.Scanner;
public class Strong{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int sum = 0;
        int original = num;

        while(num > 0){

            int digit = num % 10;

            int fact = 1;

            for(int i = 1; i <= digit; i++){
                fact = fact*i;
            }

            sum = sum + fact;
            num = num /10;
        }
        if (sum == original){
            System.out.println("is strong no");
        }
        else{
            System.out.println("no storng");
        }
    }
}