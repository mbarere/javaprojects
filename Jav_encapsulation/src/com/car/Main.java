package com.car;

public  class Main{

    public static void main (String[] args){

        car myCar = new car("mercedes","2004",20000.3);

        System.out.println(myCar.getModel());
        System.out.println(myCar.getyear());
        System.out.println(myCar.getAmount());


    }


}

