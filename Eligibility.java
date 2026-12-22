import java.util.Scanner;
public class Eligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int mark = sc.nextInt();
    
        Boolean feepaid = sc.nextBoolean();
        Boolean eligible = mark >= 75 && feepaid;

        System.out.println(eligible);
        sc.close();
    }
}