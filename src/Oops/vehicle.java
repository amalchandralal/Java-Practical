
package Oops;
public class vehicle {

    String name;
    int manufactureYear;
    String engineType;


    public vehicle(String name, int manufactureYear, String engineType) {
        this.name = name;
        this.manufactureYear = manufactureYear;
        this.engineType = engineType;
    }


    void displayVehicle() {
        System.out.println("Vehicle Name       : " + name);
        System.out.println("Manufacture Year   : " + manufactureYear);
        System.out.println("Engine Type        : " + engineType);
    }


    public static void main(String[] args) {
        vehicle vehicle1 = new  vehicle("Honda City", 2022, "Petrol");
        vehicle1.displayVehicle();
    }
}
