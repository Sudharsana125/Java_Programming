import java.util.*;
class College extends Thread{
    public void run(){
        System.out.println("Session" + Thread.currentThread().getName());
        System.out.println("Prepare" + Thread.currentThread().getName());
        System.out.println("Exam" + Thread.currentThread().getName());

    }
}
public class s1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        try{
            College s1 = new College();
            s1.setName("Thread-1");
            System.out.println("Thread -1 status :" + s1.isAlive());
            s1.start();
            s1.join();
            College s3 = new College();
            s3.setName("Thread-2");
            System.out.println("Thread-2 Status :" +s3.isAlive());
            s3.start();
            College s5 = new College();
            s5.setName("Thread-3");
            System.out.println("Thread-3 Status:" + s5.isAlive());
            s5.start();
        }
        catch(InterruptedException e){
            System.out.println(e);
        }
    }  
}