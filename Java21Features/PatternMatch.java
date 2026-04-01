package Java21Features;

public class PatternMatch {
    public static void main(String[] args) {
        Object obj = "Java";

        if (obj instanceof String s) {
            System.out.println(s.toUpperCase());
        }
    }
}


//if(obj instanceof String) {
//String s = (String) obj;
//}