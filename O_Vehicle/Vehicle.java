package OOP_Vehicle;

import java.util.Scanner;

public abstract class Vehicle implements IVehicle {

    private String ID;
    private String Brand;
    private String Model;
    private double rentalPricePerDay;

    public Vehicle() {
    }

    public Vehicle(String ID, String Brand, String Model, double rentalPricePerDay) {
        this.ID = ID;
        this.Brand = Brand;
        this.Model = Model;
        this.rentalPricePerDay = rentalPricePerDay;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getBrand() {
        return Brand;
    }

    public void setBrand(String Brand) {
        this.Brand = Brand;
    }

    public String getModel() {
        return Model;
    }

    public void setModel(String Model) {
        this.Model = Model;
    }

    public double getRentalPricePerDay() {
        return rentalPricePerDay;
    }

    public void setRentalPricePerDay(double rentalPricePerDay) {
        this.rentalPricePerDay = rentalPricePerDay;
    }

    Scanner cn = new Scanner(System.in);

    @Override

    public void addVehicle() {
        System.out.println("ID: ");
        setID(cn.nextLine());
        System.out.println("Brand: ");
        setBrand(cn.nextLine());
        System.out.println("Model: ");
        setModel(cn.nextLine());
        System.out.println("Rental Price Per Day: ");
        setRentalPricePerDay(cn.nextDouble());
        cn.nextLine();
    }

    @Override
    public void updateVehicle() {
        cn.nextLine();
        System.out.println("Brand: ");
        setBrand(cn.nextLine());
        System.out.println("Model: ");
        setModel(cn.nextLine());
        System.out.println("Rental Price Per Day: ");
        setRentalPricePerDay(cn.nextDouble());
        cn.nextLine();
    }

    @Override
    public void displayDetails() {
        System.out.println("ID: " + getID()
                + " Brand: " + getBrand()
                + " Model: " + getModel()
                + " Rental Price Per Day: " + getRentalPricePerDay());
    }
}
