//subclass

public class Moto extends Vehicle {
    int cylinder;
    public Moto(String brand, String model, int cylinder){
        super(brand, model);
        this.cylinder = cylinder;
    }
    @Override
    public void info(){
        System.out.printf("Moto ->%nBrand: %s%nModel: %s%nDoors: %d%n", brand, model, this.cylinder);
        System.out.println("--");
    }
}
