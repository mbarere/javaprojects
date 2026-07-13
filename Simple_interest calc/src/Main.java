import java.util.Scanner;
import java.text.NumberFormat;

public class Main {

    static double simp_int( double principal, double rate, double time) {
        return (principal * rate * time) / 1200;
    }

    static double amnt (  double time, double principal,double rate) {
  double monthlyRate = rate/100/12;
  double amount = principal * Math.pow(1 + monthlyRate ,time );

        return amount;
    }
    static double comp_int(   double principal,double amount) {
        return amount - principal;
    }
    public static void main (String[] args) {

        double time;
        double rate;
        double principal;




        Scanner sc = new Scanner(System.in);

        while (true){
            System.out.print("enter your earnings:");

            if(sc.hasNextDouble()){
                principal = sc.nextDouble();

                if(principal > 0){
                    break;
                }
                else {
                    System.out.println("ERROR:NUMBER SHOULD BE GREATER THAN ZERO");
                }

            }
            else {
                System.out.println("Error:NUMBERS ONLY");
                sc.next();
            }

            }

        while (true) {

            System.out.print("rate:");
         // ensuring only integer are input
            if (sc.hasNextDouble()) {
                rate = sc.nextDouble();
             // input is greater than zero
                if (rate > 0) {
                    break;
                } else {
                    System.out.println("ERROR:rate is less than zero");
                }
            }
            else
             {
                System.out.println("ERROR:Invalid input");
                sc.next();
            }
        }

        while (true){

            System.out.print("time_in_months:");
            if(sc.hasNextDouble()) {
                time = sc.nextDouble();

                if (time > 0) {

                    break;
                } else {
                    System.out.println("ERROR:please enter the valid period");
                }
            }
            else {
                System.out.println("ERROR:invalid input");
                sc.next();




            }


        }

       //function calling
        double simple_interest =  Main.simp_int(  principal, rate, time );

        //converting to currency form
        NumberFormat currency = NumberFormat.getCurrencyInstance();


        System.out.println("your simple interest is " + currency.format(simple_interest));




        double amnt = Main.amnt (    time,  principal, rate);

        NumberFormat curren = NumberFormat.getCurrencyInstance();

        System.out.println("Your amount " + curren.format(amnt));


        double compound_interest = Main.comp_int( principal,  amnt);
        NumberFormat currenc = NumberFormat.getCurrencyInstance();

        System.out.println("Your compund interest is " + currenc.format(compound_interest));


    }
}






















