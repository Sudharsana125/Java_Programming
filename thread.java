import java.util.*;
class Semester extends Thread {
    public void run() {
        System.out.println("Teaching" + Thread.currentThread().getName());
    }
}