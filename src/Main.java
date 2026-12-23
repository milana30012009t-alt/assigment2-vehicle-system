public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle moto = new Motorcycle("Yamaha", 2019, false);
        Truck truck = new Truck("Volvo", 2018, 12.5, 3);
        ElectricCar tesla = new ElectricCar("Tesla", 2023, 4, 75);

        Driver aigerim = new Driver("Aigerim", "KZ-12345");
        Driver timur = new Driver("Timur", "KZ-67890");

        car.setDriver(aigerim);
        moto.setDriver(aigerim);
        truck.setDriver(timur);

        Vehicle[] vehicles = {car, moto, truck, tesla};

        System.out.println("=== Vehicles ===");
        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            System.out.println();
        }

        System.out.println("=== Drivers ===");
        for (Vehicle v : vehicles) {
            System.out.print(v.getBrand() + " -> ");
            v.displayDriver();
        }

        System.out.println();
        System.out.println("=== Vehicle age in 2026 ===");
        for (Vehicle v : vehicles) {
            System.out.println(v.getBrand() + ": " + v.getAge(2026) + " years");
        }
    }
}