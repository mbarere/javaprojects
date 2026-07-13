package get.set;

public class Main {

    public static void main(String[] args) {

        student s = new student();

        // using setters
        s.setName("Robert");
        s.setMarks(85);

        // using getters
        System.out.println(s.getName());
        System.out.println(s.getMarks());
    }
}
