package Package_1;
import  Package_2.*;
import java.util.Scanner;

public class B {
    Scanner sc = new Scanner(System.in);
    protected int age = 22;
    public String name = "baby";
    private String Bank_name = "kcb";

    protected double balance ;
    public void setbalance(){
        System.out.println("enter your balance: ");
        if (sc.hasNextInt()) {
            balance = sc.nextInt();
        }
         else {
            System.out.println("enter integer");
            }
        System.out.println(name + " your balance is " + balance + " in " + Bank_name + " bank ");

        }


    }

