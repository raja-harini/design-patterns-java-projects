public class Logger{
    private static Logger instance=null;
    private Logger(){
        System.out.println("Logger Initialized");
    }
    public static Logger getInstance(){
        if(instance==null){
            instance=new Logger();
        }
        return instance;
    }
    public void printMessage(String message){
        System.out.println(message+" created successfully");
    }
}