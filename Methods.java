import java.util.Scanner;
public class Methods {

    static void add(int a, int b, int c){
        
        if(a>b && a>c){
            System.out.println("a" + a);
        }
        else if(b>c && b>a){
            System.out.println("b" + b);
        }
        else{
            System.out.println("c" + c);
        }

        
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        add(a, b, c);

    }
}