package Java25Features;

public class Pattern25 {
    public static void main(String[] args) {
        Object obj = 100;

        switch (obj) {
            case Integer i -> System.out.println(i * 2);
            default -> System.out.println("Unknown");
        }
    }
}

//if(obj instanceof Integer) {
//        }