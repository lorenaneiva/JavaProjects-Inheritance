public class Main {
    public static void main(String[] args){
        Vehicle[] vehicles = new Vehicle[3]; // can store both car and motorcycle

        vehicles[0] = new Car("Toyota", "Corolla", 4);
        vehicles[1] = new Moto("Honda", "CB500", 500);
        vehicles[2] = new Car("Ford", "Focus", 2);
        for (Vehicle v : vehicles){
            v.info();
        }
    }
}
