public class UpiPayment implements Payment{
    @Override
    public void pay(double amount){
        System.err.println("Paid Rs. "+amount+" using UPI");
    }
}
