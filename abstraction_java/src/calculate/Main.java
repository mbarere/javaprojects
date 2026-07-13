package calculate;
import java.util.Scanner;

abstract class Calculator {
    Scanner sc = new Scanner(System.in);
    // abstract method - subclasses MUST implement this
    abstract double calculate(double a, double b);
    // regular method - shared by all subclasses
    void displayResult() {
       double a = 0,b = 0;

        System.out.println("Enter first number: ");
        while(true) {
            if (sc.hasNextDouble()) {
                a = sc.nextDouble();
                break;
            }
            else {
                System.out.println("only numbers:");
                sc.next();
            }
        }
        System.out.println("Enter second Number: ");
        while(true) {
            if (sc.hasNextDouble()) {
                b = sc.nextDouble();
                break;
            }
            else {
                System.out.println("Enter valid number");
                sc.next();
            }
        }
        System.out.println("Result: " + calculate(a,b));
    }
}
// Addition
class Add extends Calculator {
    double calculate(double a, double b)
    {
        return a + b;
    }
}
// Subtraction
class Subtract extends Calculator {
    double calculate(double a, double b)
    {
        return a - b;
    }
}

// Multiplication
class Multiply extends Calculator {
    double calculate(double a, double b)
    {
        return a * b;
    }
}

// Division
class Divide extends Calculator {
    double calculate(double a, double b) {
        if (b == 0) {
            System.out.println("Cannot divide by zero!");
            return 0;
        }
        return a / b;
    }
}

// Main class
public class Main {

    public static void main(String[] args) {
        Scanner sd = new Scanner(System.in);
        System.out.println("JAVA CALCULATOR\n 1.Adittion\n 2.Subtraction\n 3.Multiplication\n 4.Division\n");
        System.out.println("Enter your choice: ");
        Calculator calc;
     if (sd.hasNextInt()){
        int  choice = sd.nextInt();

        if (choice==1){
            calc = new Add();
            calc.displayResult();
        }
        else if (choice==2){
            calc = new Subtract();
            calc.displayResult();

        }
        else if (choice==3){
            calc = new Multiply();
            calc.displayResult();

        } else if (choice==4) {
            calc = new Divide();
            calc.displayResult();

        }
    }

    }
}
