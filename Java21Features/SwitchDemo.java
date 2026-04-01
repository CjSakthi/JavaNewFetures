package Java21Features;

public class SwitchDemo {
    public static void main(String[] args) {
        int day = 1;

        String result = switch(day) {
            case 1 -> "Monday";
            default -> "Other";
        };

        System.out.println(result);
    }
}