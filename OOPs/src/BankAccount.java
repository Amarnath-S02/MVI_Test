public class BankAccount {
    private long account_number;
    private double balance;

    public long getAccount_number() {
        return account_number;
    }

    public void setAccount_number(long account_number) {
        this.account_number = account_number;
    }

    public  void  deposit(double amount){
     if(amount>0){
         this.balance+=amount;
         System.out.println("Rs "+amount+"Amount deposited to you Account"+this.account_number);
     }else{
         System.out.println("Amount not inserted sucessfully");
     }
    }

    public void withdraw(double amount){
        if(amount>0 && amount<balance){
            balance-=amount;
            System.out.println("Amount withdrawed sucessfully");
        }else{
            System.out.println("Operation failed");
        }
    }
    public  double checKbalance(){
        return this.balance;
    }
    @Override
    public String toString() {
        return ("A/c: " + account_number + "Balance: " + balance);
    }
}

class MyClass{

    public static void main(String[] args) {
        BankAccount bk=new BankAccount();
        bk.setAccount_number(123456789);
        bk.deposit(5000);
        bk.withdraw(500);

        System.out.println(bk.getAccount_number());
        System.out.println(bk.checKbalance());


    }
}
