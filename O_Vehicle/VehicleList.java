package OOP_Vehicle;

import java.util.ArrayList;

public class VehicleList {

    ArrayList<Vehicle> vehicleList = new ArrayList<>();

    public void addVehicle(Vehicle vehicle) {
        vehicleList.add(vehicle);
    }

    public boolean updateVehicleByID(String ID) {
        for (Vehicle vehicle : vehicleList) {
            if (vehicle.getID().equalsIgnoreCase(ID)) {
                vehicle.updateVehicle();
                return true;
            }
        }
        return false;
    }

    public boolean deleteVehicleByID(String ID) {
        for (Vehicle vehicle : vehicleList) {
            if (vehicle.getID().equalsIgnoreCase(ID)) {
                vehicleList.remove(vehicle);
                return true;
            }
        }
        return false;
    }

    public void findVehicleByID(String ID) {
        for (Vehicle vehicle : vehicleList) {
            if (vehicle.getID().equalsIgnoreCase(ID)) {
                vehicle.displayDetails();
                return;
            }
        }
        System.out.println("Vehicle not found!");
        System.out.println("---------------------------");
    }

    public void displayAllVehicles() {
        for (Vehicle vehicle : vehicleList) {
            vehicle.displayDetails();
        }
    }
}
