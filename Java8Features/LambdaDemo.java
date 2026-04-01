package Java8Features;

public class LambdaDemo {
    public static void main(String[] args) {
        Runnable r = () -> System.out.println("Lambda Running");
        r.run();
    }
}

//Runnable r = new Runnable() {
//    public void run() {
//        System.out.println("Running");
//    }
//};