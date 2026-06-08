import java.util.Objects;

public class HWCars implements Comparable<HWCars> {
    private String model;
    private int year;
    private int regnummer;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        HWCars hwCars = (HWCars) o;
        return year == hwCars.year && regnummer == hwCars.regnummer && Objects.equals(model, hwCars.model);
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, year, regnummer);
    }

    @Override
    public String toString() {
        return "HWCars{" +
                "model='" + model + '\'' +
                ", year=" + year +
                ", regnummer=" + regnummer +
                '}';
    }

    public HWCars(String model, int year, int regnummer) {
        this.model = model;
        this.year = year;
        this.regnummer = regnummer;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getRegnummer() {
        return regnummer;
    }

    public void setRegnummer(int regnummer) {
        this.regnummer = regnummer;
    }

    @Override
    public int compareTo(HWCars other) {
        int res = other.model.compareToIgnoreCase(this.model);
        if (res == 0)
            res = Integer.compare(year,other.year);
        return res;
    }
}















