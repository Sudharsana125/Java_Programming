import java.util.Scanner;
public class large{
    public static void main(String[] main){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
   

        for(int i = 0; i <arr.length; i++){
            arr[i] = sc.nextInt();
        }
        int evencount = 0;
        int oddcount = 0;
        for(int i = 1; i < arr.length; i++){
            if(arr[i] % 2 == 0){
                evencount++;
            }
            else if(arr[i] % 2 !=0){
                oddcount++;
            }
        }
        System.out.println("even:" + evencount);
        System.out.println("odd:"+ oddcount);
    }
}