//subclass

public class Car extends Vehicle {
    int doorsNumber;

    public Car(String brand, String model, int doorsNumber){
        super(brand, model);
        this.doorsNumber = doorsNumber;
    }
    @Override
    public void info(){
        System.out.printf("Car ->%nBrand: %s%nModel: %s%nDoors: %d%n", brand, model, this.doorsNumber);
        System.out.println("--");
    }
}
