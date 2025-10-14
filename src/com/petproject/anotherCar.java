package com.petproject;

public class anotherCar {

    //attribute fields:
    public String model;

    //constructor method:
    public anotherCar(String model) {
        this.model = model; 
    }    
    //behaviors:
    public void getModel(){
        System.out.println("This car is a: " + model);
    }
}