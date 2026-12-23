# Vehicle Management System

Assignment 2, OOP (Java).

## A. Project Overview

The program works with different vehicles and their drivers. Every vehicle can
start and stop its engine in its own way and show its info. Drivers can be
assigned to vehicles, and one driver can have more than one vehicle.

Classes: Vehicle, Car, Motorcycle, Truck, ElectricCar, Driver, Main.

What was used:
- inheritance (Car, Motorcycle, Truck extend Vehicle)
- abstract class (Vehicle with abstract startEngine and stopEngine)
- method overriding (every subclass has its own startEngine, stopEngine, displayInfo)
- super (subclasses call super(brand, year) in the constructor)
- composition and aggregation (Vehicle has a Driver, one Driver has two vehicles)
- array of objects (Vehicle[] with different vehicle types)
- multi-level inheritance (ElectricCar extends Car, Car extends Vehicle)

## B. Class Hierarchy

![UML diagram](docs/uml-diagram.png)

### Vehicle
This is the abstract superclass.
- Fields: brand and year (protected), driver (private)
- Constructor: takes brand and year
- Abstract methods: startEngine(), stopEngine(). They don't have a body, every subclass writes its own version
- Normal method: displayInfo() prints brand and year
- setDriver() gives a driver to the vehicle, displayDriver() shows the driver or "No driver assigned" if there is no driver (null check)
- getAge(int) has default access

### Subclasses
- Car: doors, fuelType
- Motorcycle: hasSidecar
- Truck: capacity, numAxles
- ElectricCar: batteryCapacity. It extends Car, so Car is the direct superclass and Vehicle is the indirect one

All of them call super(...) in the constructor, so brand and year are set in Vehicle.

### Overridden methods
- startEngine() and stopEngine(): each vehicle does it differently (Car with a key, Motorcycle with a button, Truck with a diesel engine, ElectricCar silently)
- displayInfo(): first calls super.displayInfo() for brand and year, then prints its own fields

### Driver
- Fields: name, licenseNumber (private)
- Method: displayDriverInfo()
- Composition: Vehicle has a Driver field
- Aggregation: the same driver (Aigerim) is used for the Toyota and the Yamaha

### Access modifiers
- private: fields that only the class itself can use
- protected: brand and year, so subclasses can use them directly
- public: constructors and methods that other classes call
- default (no modifier): getAge(), it works only inside the same package

## C. How to Compile and Run

```
cd src
javac *.java
java Main
```

## D. Screenshots

![Program output](docs/screenshots/output.png)

## E. Reflection

Inheritance made the code shorter. Brand, year and displayInfo are written only
once in Vehicle, and all subclasses get them. Because Vehicle is abstract, every
subclass has to write startEngine and stopEngine, so I can't forget them.

Overriding helped to make each vehicle different. In Main I just call
v.startEngine() in a loop, and every vehicle starts in its own way. The hard part
for me was the difference between protected and default, and also when I need
super. Git was also new for me this time: branches, merge, and the difference
between .gitignore and .gitkeep.