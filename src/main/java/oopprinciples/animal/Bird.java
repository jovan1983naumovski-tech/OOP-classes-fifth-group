package oopprinciples.animal;

public class Bird extends Animal {

    String beakType;

    public Bird(int age, String color, String type, String name, String beakType) {
        super(age, color, name, type);
        this.beakType = beakType;
    }

    public Bird() {
    }

    public void setbeakType(String beakType) {
        this.beakType = beakType;
    }

    public String getbeakType() {
        return beakType;
    }

}