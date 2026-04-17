public class MainApp {
    public static void main(String[] args) {
        UserService userService=new UserService();
        OrderService orderService=new OrderService();
        userService.createUser();
        orderService.createOrder();

        Logger logger1=Logger.getInstance();
        Logger logger2=Logger.getInstance();
        System.out.println(logger1);
        System.out.println(logger2);
    }
}
