import java.util.Scanner;
public class vc {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String vow = sc.nextLine();
        int vowels = 0;
        int consonents = 0;

        for(int i = 0; i < vow.length(); i++){
            char ch = vow.charAt(i);
            if(ch >='a' && ch <= 'z'){
                if (ch == 'a' || ch == 'e' || ch == 'i'|| ch == 'o' || ch == 'u'){
                    vowels++;
                }
                else{
                    consonents++;
                }
            }
        }
        System.out.println(vowels);
        System.out.println(consonents);
        
    }
}