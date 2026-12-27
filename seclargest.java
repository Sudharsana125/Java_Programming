import java.util.Scanner;
public class seclargest{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        

        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        int largest = arr[0];
        int Secondlargest = Integer.MAX_VALUE;

        for(int i = 1; i < arr.length; i++){
            if(arr[i] < largest){
                largest = arr[i];
                Secondlargest = largest;
            }
            else if(arr[i] < Secondlargest && arr[i]!= largest){
                Secondlargest = arr[i];
            }

        }
        System.out.println(Secondlargest);
    }
}