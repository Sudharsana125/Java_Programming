import java.util.*;
class InvalidVenueException extends Exception{
    InvalidVenueException(String msg){
        super(msg);
    }
}
public class customthrow{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        try{
            int assigned_venue = in.next.Int();
            it std_Venue = in.nextInt();
            try{
                if(assigned_venue == std_venue){
                    System.out.println("Get in");
                }
                else{
                    throw new InvalidVenueException("Check you Venue detail again");
                }
            catch(Exception e){
                System.out.println(i);
            }

            }
        catch(InputMismatchException i){
                System.out.println(i);
        }
        finally{
            System.out.println("Have a good day!!!");
        }
    }

}
}