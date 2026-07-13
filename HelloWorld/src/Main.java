 import java.util.Scanner;
public  class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        while (true) {
            System.out.println("enter yours: ");

        String next = scanner.nextLine().trim();

        if (next.length() <= 11) {
            System.out.println(next.length());
        } else {
            System.out.println("too long");
            break;
        }

        }

    }
}