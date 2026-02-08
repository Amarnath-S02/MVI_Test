class CreditCard implements  Payment{
    @Override
    public void pay(){
        System.out.println("amount paid using CreditCard..");
    }
}

class UPI implements Payment{
    @Override
    public  void pay(){
        System.out.println("Amount paid Using Upi");
    }
}
public class PaymentOptions {
    public static void main(String[] args) {

        Payment crCard=new CreditCard();
        crCard.pay();

        Payment upi=new UPI();
        upi.pay();
    }
}
