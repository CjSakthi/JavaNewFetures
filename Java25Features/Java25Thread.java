package Java25Features;

public class Java25Thread {
    public static void main(String[] args) {
        for(int i=0;i<3;i++){
            Thread.startVirtualThread(() ->
                    System.out.println("Task running")
            );
        }
    }
}