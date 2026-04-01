package Java8Features;

import java.util.*;

public class StreamDemo {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4);

        list.stream()
                .filter(x -> x % 2 == 0)
                .forEach(System.out::println);
    }
}



//for(Integer i : list) {
//        if(i % 2 == 0) {
//        System.out.println(i);
//    }
//            }