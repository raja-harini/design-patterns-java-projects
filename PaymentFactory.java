public class PaymentFactory {
    public static Payment getPayment(String type){
        if(type==null){
            return null;
        }
        if(type.equalsIgnoreCase("CREDITCARD")){
            return new CreditCardPayment();
        }
        else if(type.equalsIgnoreCase("UPI")){
            return new UpiPayment();
        }
        return null;
    }
}
