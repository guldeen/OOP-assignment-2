public class Main {

    public static void main(String[] args) {

        Car car = new Car("BMW", 2022, 4, "Petrol");

        Motorcycle motorcycle =
                new Motorcycle("Yamaha", 2023, true);

        Truck truck = new Truck("Volvo", 2020, 15.5, 3);


        Driver driver1 = new Driver("Ali", "ABC123");
        Driver driver2 = new Driver("Dana", "XYZ456");


        car.setDriver(driver1);
        motorcycle.setDriver(driver2);
        truck.setDriver(driver1);


        Vehicle[] vehicles = {car, motorcycle, truck};


        System.out.println("VEHICLE INFORMATION");

        for (int i = 0; i < vehicles.length; i++) {

            System.out.println("\n--------------------");

            vehicles[i].startEngine();

            vehicles[i].displayInfo();

            vehicles[i].stopEngine();
        }

        System.out.println("\nDRIVER INFORMATION");

        for (int i = 0; i < vehicles.length; i++) {

            System.out.println("\nVehicle number: " + (i + 1));

            Driver currentDriver = vehicles[i].getDriver();

            if (currentDriver != null) {
                currentDriver.displayDriverInfo();
            } else {
                System.out.println("No driver assigned.");
            }
        }
    }
}
