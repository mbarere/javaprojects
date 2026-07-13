package scanner.get;

import java.util.Scanner;

public class marks {

    private int score;
    private String name;

    Scanner sc  = new Scanner(System.in);

    public void setScore() {
        while (true) {
            System.out.println("enter your score: ");
            if (sc.hasNextInt()) {
                score = sc.nextInt();
                break;
            } else {
                System.out.println("only integer allowed");
                sc.next();
            }
        }
    }
    public void setName(){
        System.out.println("Enter your name: ");
        if (sc.hasNextLine())
          sc.nextLine();
         name = sc.nextLine();
    }
    public  int getScore(){

        return score;
    }
    public String getName() {
        return name;
    }
    public void remark(){

        if (score >= 50) {
            System.out.println("CONGRATULATIONS!!!, " + name + " you passed, " + score + " is good ");
        }
        else {
            System.out.println("MOTHERFUCKER!!!!," + name + " try harder, "+ score + " is not that good ");
        }

    }
}
