import java.util.Scanner;
public class Stringss{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();

        String Reverse = "";
        for(int i = name.length()-1; i >= 0; i--){
            Reverse = Reverse + name.charAt(i);
        }
        System.out.println("the reverse name is :" + Reverse);
    }
}