package Java25Features;

import java.util.List;

public class CleanCode {
    public static void main(String[] args) {
        var list = List.of(1,2,3);

        list.forEach(System.out::println);
    }
}


//List<Integer> list = new ArrayList<>();