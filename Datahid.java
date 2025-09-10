class BankAccount{
    private double balance;
    public double getBalance(){
        return balance;
    }
    public void deposit (double amount) {
        if(amount>0){
            balance+=amount;
        }else{
            System.out.println("Enter a valid amount");
        }
    }
    public void withdraw(double amount){
        if(amount > 0 && amount <=balance){
            balance-=amount;
        }else{
            System.out.println("Enter a valid amount");
        }
    }
}
public class Datahid {
    public static void main(String[] args){

    }
}
