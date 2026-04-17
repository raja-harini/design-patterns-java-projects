public class CreditCardPayment implements Payment{
    @Override
    public void pay(double amount){
        System.err.println("Paid Rs. "+amount+" using Credit Card");
    }
}
