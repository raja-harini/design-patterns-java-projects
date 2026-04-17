public class MainApp {
    public static void main(String[] args) {
        Payment payment1=PaymentFactory.getPayment("CREDITCARD");
        payment1.pay(50000);
        Payment payment2=PaymentFactory.getPayment("UPI");
        payment2.pay(6000);
    }
}
