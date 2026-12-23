public class ElectricCar extends Car {
    private int batteryCapacity;

    public ElectricCar(String brand, int year, int doors, int batteryCapacity) {
        super(brand, year, doors, "Electric");
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public void startEngine() {
        System.out.println("Electric car " + brand + ": motor started silently");
    }

    @Override
    public void stopEngine() {
        System.out.println("Electric car " + brand + ": motor stopped");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Battery: " + batteryCapacity + " kWh");
    }

    public int getBatteryCapacity() {
        return batteryCapacity;
    }
}