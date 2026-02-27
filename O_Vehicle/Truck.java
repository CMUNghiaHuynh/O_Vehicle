package OOP_Vehicle;

import java.util.Scanner;

public class Truck extends Vehicle {

    Scanner cn = new Scanner(System.in);
    private double loadCapacity;
    private double distance;

    public Truck() {

    }

    public Truck(String id, String brand, String model, double rentalPricePerDay,
            double loadCapacity, double distance) {
        super(id, brand, model, rentalPricePerDay);
        this.loadCapacity = loadCapacity;
        this.distance = distance;
    }

    public double getLoadCapacity() {
        return loadCapacity;
    }

    public void setLoadCapacity(double loadCapacity) {
        this.loadCapacity = loadCapacity;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    @Override
    public void addVehicle() {
        super.addVehicle();
        System.out.println("Load Capacity: ");
        setLoadCapacity(cn.nextDouble());
        cn.nextLine();
        System.out.println("Distance: ");
        setDistance(cn.nextDouble());
        cn.nextLine();
        System.out.println("-------Completed!---------");
    }

    @Override
    public void updateVehicle() {
        super.updateVehicle();
        System.out.println("Load Capacity: ");
        setLoadCapacity(cn.nextDouble());
        cn.nextLine();
        System.out.println("Distance: ");
        setDistance(cn.nextDouble());
        cn.nextLine();
        System.out.println("-------Completed!---------");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("-> Load Capacity: " + getLoadCapacity()
                + "-> Distance: " + getDistance());
       
    }

}
