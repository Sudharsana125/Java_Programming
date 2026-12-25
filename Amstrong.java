import java.util.Scanner;
public class Amstrong{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int original = num;
        int temp = num;
        int count = 0;
        int total = 0;

        while(temp > 0){
            count++;
           temp= temp / 10;
        }
        temp = num;
        
        while(temp > 0){
            int digit = temp % 10;
            total = total + (int)Math.pow(digit, count);
            temp = temp/10;
        }
        if (total== original){
            System.out.println(num + " " + "is Amstrong");
        }
        else{
            System.out.println(num + " " + "is not Amstrong");
        }
    }
}