import java.io.*;
public class Exception{
    public static void main(String[] args){
        try{
            FileReader fd = new FileReader("test.text");
            System.out.println("File accessed");
        }
        catch(FileNotFoundException e){
            System.out.println("EXCEPTION:" + e);
        }
    }
}