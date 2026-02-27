package OOP_Vehicle;

import java.util.Scanner;

public class Processor {

    public static void main(String[] args) {
        Scanner cn = new Scanner(System.in);
        VehicleList list = new VehicleList();
        int next = 1;
        do {
            System.out.println(" =========MENU======== "
                    + "\n1. Add a new car (Car) "
                    + "\n2. Add a new truck (Truck) "
                    + "\n3. Update vehicle by ID "
                    + "\n4. Delete vehicle by ID "
                    + "\n5. Find vehicle by ID "
                    + "\n6. Display all vehicles ");

            System.out.println("Please choice (choice and enter to continue): ");
            int choice = cn.nextInt();
            cn.nextLine();

            switch (choice) {
                case 1:
                    Car car = new Car();
                    car.addVehicle();
                    list.addVehicle(car);
                    break;
                case 2:
                    Truck truck = new Truck();
                    truck.addVehicle();
                    list.addVehicle(truck);
                    break;

                case 3:
                    System.out.println("Enter ID to update: ");
                    list.updateVehicleByID(cn.nextLine());
                    break;

                case 4:
                    System.out.println("Enter ID to delete: ");
                    list.deleteVehicleByID(cn.nextLine());
                    break;

                case 5:
                    System.out.println("Enter ID to find: ");
                    list.findVehicleByID(cn.nextLine());
                    break;

                case 6:
                    list.displayAllVehicles();
                    break;

                default:

            }
            System.out.print("Continue? 1 yes / 0 no: ");
            next = cn.nextInt();
            cn.nextLine();
        } while (next != 0);
    }
}
