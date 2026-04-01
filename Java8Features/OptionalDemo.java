package Java8Features;

import java.util.Optional;

public class OptionalDemo {
    public static void main(String[] args) {
        Optional<String> name = Optional.ofNullable(null);
        System.out.println(name.orElse("Default"));
    }
}



//String name = null;
//System.out.println(name.length()); // Error