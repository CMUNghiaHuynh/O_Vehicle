package OOP_Vehicle;

import java.util.Scanner;

public class Car extends Vehicle {

    Scanner cn = new Scanner(System.in);
    private int numberOfSeats;
    private String fuelType;

    public Car() {
    }

    public Car(String ID, String Brand, String Model, double rentalPricePerDay) {
        super(ID, Brand, Model, rentalPricePerDay);
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    @Override
    public void addVehicle() {
        super.addVehicle();
        System.out.println("Number Of Seats: ");
        setNumberOfSeats(cn.nextInt());
        cn.nextLine();
        System.out.println("Fuel Type: ");
        setFuelType(cn.nextLine());
        System.out.println("-------Completed!---------");
    }

    @Override
    public void updateVehicle() {
        super.updateVehicle();
        System.out.println("Number Of Seats: ");
        setNumberOfSeats(cn.nextInt());
        cn.nextLine();
        System.out.println("Fuel Type: ");
        setFuelType(cn.nextLine());
        System.out.println("-------Completed!---------");
    }

    @Override
    public void displayDetails() {
        super.updateVehicle();
        System.out.println("-> Number Of Seats: " + getNumberOfSeats());
        System.out.println("-> Fuel Type: " + getFuelType());       
    }
}
