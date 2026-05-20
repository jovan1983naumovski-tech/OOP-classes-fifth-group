package oopprinciples.electronicDevice;

public class Smartphone extends ElectronicDevice {
    int numberOfCards;

    public Smartphone(String name, String brand, String model, String color, int price, int numberOfCards) {
        super(name, brand, model, color, price);
        this.numberOfCards = numberOfCards;
    }

    public Smartphone() {
    }

    public void setNumberOfCards(int numberOfCards) {
        this.numberOfCards = numberOfCards;
    }

    public int getNumberOfCards() {
        return numberOfCards;
    }

    @Override
    public String unlockingDevice() {
        return "This smartphone " + getBrand() + " " + getModel() + " is unlocked";
    }
}