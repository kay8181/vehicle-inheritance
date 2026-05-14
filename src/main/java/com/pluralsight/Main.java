package com.pluralsight;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Car car1 = new Car();
        car1.setColor("Pink");
        car1.getNumberOfPassengers();

        Hovercraft hovercraft1 = new Hovercraft();
        hovercraft1.setFuelCapacity(3);
        hovercraft1.getColor();

        Moped moped1 = new Moped();
        moped1.setColor("Blue");
        moped1.getFuelCapacity();

        SemiTruck semiTruck1 = new SemiTruck();
        semiTruck1.setNumberOfPassengers(2);
        semiTruck1.getCargoCapacity();

        System.out.println(car1.getColor());
        System.out.println(moped1.getColor());
        System.out.println(semiTruck1.getNumberOfPassengers());

    }
}