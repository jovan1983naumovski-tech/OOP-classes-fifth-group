package oopprinciples.inhabitatPlace;

public class City extends inhabitatPlace {
    boolean isCapitalCity;
    int numberOfBulevars;

    public City(String name, int population, String major, boolean isCapitalCity, int numberOfBulevars) {
        super(name, population, major);
        this.isCapitalCity = isCapitalCity;
        this.numberOfBulevars = numberOfBulevars;
    }

    public City() {
    }

    public void setCapitalCity(boolean isCapitalCity) {
        this.isCapitalCity = isCapitalCity;
    }

    public void setNumberOfBulevars(int numberOfBulevars) {
        this.numberOfBulevars = numberOfBulevars;
    }

    public boolean getIsCapitalCity() {
        return isCapitalCity;
    }

    public int getNumberOfBulevars() {
        return numberOfBulevars;
    }

    @Override
    public String drinkMilk() {
        return "Citizens from " + name + " mostly drink factory milk";
    }
}