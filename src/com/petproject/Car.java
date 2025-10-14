package com.petproject;

//Inheritance: the `extends` keyword declares Pet as the superclass of Cat. 
//With `extends `, the Cat class now `inherits` attributes and behaviros from Pet.  
public class Car {

    private int year;
    private String make;
    private String model;

    //constructor method
    public Car(int year, String model, String make){
        //the super() method accesses the public variable in the superclass, Pet.java
        super();
        this.year = year;
        this.model = model;
        this.make = make;
    }

    //behaviors
    public void vroom() {
        System.out.println("vroom! the " + year + " " + make + " " + model + " cried.");
    }
}