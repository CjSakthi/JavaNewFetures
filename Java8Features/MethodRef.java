package Java8Features;
import java.util.*;

public class MethodRef {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("A","B");
        list.forEach(System.out::println);
    }
}