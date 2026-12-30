import java.util.Scanner;
public class fre {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String fre = sc.nextLine().toLowerCase();
        char ch = sc.next().toLowerCase().charAt(0);

        int count = 0;
        for(int i = 0; i < fre.length(); i++){
            if(fre.charAt(i) == ch){
                count++;
            }
        }
        System.out.println(count);

    }
}