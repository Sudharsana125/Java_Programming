public class Polymorphism {
    void add(int a, int b){
        System.out.println(a+b);
    }
    void add(float x, float y){
        System.out.println(x + y);
    }
    void add(int a, int b, float c){
        System.out.println(a + b + c);
    }
    public static void main(String[] args){
        Polymorphism cl = new Polymorphism();
       
        cl.add(7,8,2.5f);
        cl.add(9.5f, 2.8f); 
        cl.add(2,5);
    }

}