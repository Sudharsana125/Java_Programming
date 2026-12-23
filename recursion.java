import java.util.Scanner;
public class recursion {
    static int comp(int a , int b){
        if(p==1)
        return a;
        return a * comp(a,p-1);

    }
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();

        System.out.println(comp(a,n))
    }
}