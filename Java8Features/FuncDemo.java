package Java8Features;

@FunctionalInterface
interface MyInterface {
    void show();
}

public class FuncDemo {
    public static void main(String[] args) {
        MyInterface obj = () -> System.out.println("Hello");
        obj.show();
    }
}

