package Java21Features;

record Student(String name) {}

public class RecordDemo {
    public static void main(String[] args) {
        Student s = new Student("Sakthi");
        System.out.println(s.name());
    }
}



//class Student {
//    private String name;
//    // getter, constructor write pannanum
//}