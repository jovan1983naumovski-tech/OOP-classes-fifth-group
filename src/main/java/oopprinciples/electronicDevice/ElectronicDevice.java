package oopprinciples.electronicDevice;

public class ElectronicDevice {

    private String name, brand, model, color;
    private int price;

    public ElectronicDevice(String name, String brand, String model, String color, int price) {
        this.name = name;
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.price = price;
    }

    public ElectronicDevice() {

    }

    public void setName(String name) {
        this.name = name;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public void setPrice(int price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }
    public String getBrand() {
        return brand;
    }
    public String getModel() {
        return model;
    }
    public String getColor() {
        return color;
    }
    public int getPrice() {
        return price;
    }

    public String unlockingDevice() {
        return "The " + getBrand() + " " + getModel() + " is unlocked";
    }

}