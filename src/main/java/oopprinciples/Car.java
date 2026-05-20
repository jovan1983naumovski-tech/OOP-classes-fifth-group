package oopprinciples;

public class Car extends Vechicle{

//    atribut koj go dodavame za ovaa klasa
    int numberOflights;
    //poln konstruktor
    public Car(int speed, String color, int numberOflights){
        super(speed,color);
        this.numberOflights=numberOflights;
    }
    //prazen konstruktor
    public Car(){

    }
    //eden geter
    public void setNumberOflights(int numberOflights) {
        this.numberOflights = numberOflights;
    }
    //eden seter
    public int getNumberOflights() {
        return numberOflights;
    }
    @Override
    public String fuelType(){
        return "This Car is diesel";
    }
}
