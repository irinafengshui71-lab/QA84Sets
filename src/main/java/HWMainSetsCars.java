import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class HWMainSetsCars {
    public static void main(String[] args){

        HWCars c1 = new HWCars("BMW X3", 2020, 1001);
        HWCars c2 = new HWCars("Audi A4", 2019, 1002);
        HWCars c3 = new HWCars("VW Golf", 2021, 1003);
        HWCars c4 = new HWCars("Mercedes C", 2018, 1004);
        HWCars c5 = new HWCars("Opel Astra", 2022, 1005);
        HWCars c6 = new HWCars("Ford Focus", 2020, 1006);
        HWCars c7 = new HWCars("Tesla Model 3", 2023, 1007);
        HWCars c8 = new HWCars("Skoda Octavia", 2021, 1008);
        HWCars c9 = new HWCars("Toyota Corolla", 2019, 1009);
        HWCars c10 = new HWCars("Toyota Corolla", 2020, 1009);
        HashSet<HWCars> cars = new HashSet<HWCars>();
        cars.add(c1);
        cars.add(c2);
        cars.add(c3);
        cars.add(c4);
        cars.add(c5);
        cars.add(c6);
        cars.add(c7);
        cars.add(c8);
        cars.add(c9);
        cars.add(c10);
        printHWCarsSet(cars);


        TreeSet<HWCars> car = new TreeSet<>();
        car.add(c1);
        car.add(c2);
        car.add(c3);
        car.add(c4);
        car.add(c5);
        car.add(c6);
        car.add(c7);
        car.add(c8);
        car.add(c9);
        car.add(c10);
        printHWCarsSet(car);



    }
    private static void printHWCarsSet(Set<HWCars> set){
        for (HWCars c: set){
            System.out.println(c);
        }
        System.out.println("***********");
    }
}


