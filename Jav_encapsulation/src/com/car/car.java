package com.car;
public class car {

    private String model;
    private String year;
    private double amount;

    car(String model,String year,double amount){
        this.model = model;
        this.year = year;
        this.amount = amount;
    }
    public String getModel (){
        return model;
    }

    public String getyear() {
        return year;
    }

    public double getAmount() {
        return amount;
    }
}
