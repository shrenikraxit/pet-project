package com.petproject;

public class Main {

    public static void main(String[] args) {

        Car newCar = new Car(2020, "Corolla", "Toyota");
        // Use newCar to avoid unused variable warning
        System.out.println(newCar);

        Car anotherCar = new Car(2023, "Escalade", "Cadillac");
        anotherCar.vroom();

    }

}