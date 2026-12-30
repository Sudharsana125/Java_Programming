class bank {
    private String accname;
    private int accbal;
    public void setName(String name){
        this.accname = name;
    }
    public void setbal(int bal){
        this.accbal = bal;
    }
    public String getname(){
        return this.accname;
    }    
    public int getBal(){
        return this.accbal;
    }
    void withdraw(int amt){
        if (this.accbal>amt){
            this.accbal= this.accbal - amt;
            System.out.println("Transaction susccesfull" + this.accbal);

        }
        else{
            System.out.println("fail");
        }
    }
}

public class encapsulation {
    public static void main(String[] args){
        bank a1 = new bank();
        a1.setName("Sudharsana");
        System.out.println("Account user:" + a1.getname());
        a1.setbal(1000);
        System.out.println("Account bal:" + a1.getBal());
        a1.withdraw(100);
        System.out.println("Account bal:" + a1.getBal());
    }
}