//base 

public class Vehicle {
    protected String brand;
    protected String model;

    public Vehicle(){}
    public Vehicle(String brand, String model){
        this.brand = brand; 
        this.model = model; 
    }
    public void info(){
        System.out.printf("Vehicle ->%nBrand: %s%nModel: %s%n", this.brand, this.model);
        System.out.println("--");
    }
}
