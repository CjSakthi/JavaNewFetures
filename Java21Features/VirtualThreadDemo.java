package Java21Features;

public class VirtualThreadDemo {
    public static void main(String[] args) {
        Thread.startVirtualThread(() -> {
            System.out.println("Virtual Thread");
        });
    }
}


//new Thread(() -> {
//        System.out.println("Virtual Thread");
//}).start();