//pemajurmey

import java.util.ArrayList;

abstract class Vehicle {
    protected String plateNumber;

    public Vehicle(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public abstract double calculateFee();
}

class Bike extends Vehicle {
    public Bike(String plateNumber) {
        super(plateNumber);
    }

    @Override
    public double calculateFee() {
        return 15.0; // flat daily rate
    }
}

class Bus extends Vehicle {
    private int passengerCapacity;

    public Bus(String plateNumber, int passengerCapacity) {
        super(plateNumber);
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public double calculateFee() {
        return 50.0 + (passengerCapacity * 1.5);
    }
}

public class VehicleFleet {
    public static void main(String[] args) {
        ArrayList<Vehicle> fleet = new ArrayList<>();
        fleet.add(new Bike("BIKE-001"));
        fleet.add(new Bus("BUS-100", 40));
        fleet.add(new Bike("BIKE-002"));

        for (Vehicle v : fleet) {
            System.out.println(v.plateNumber + " rental fee: $" + v.calculateFee());
        }
    }
}
