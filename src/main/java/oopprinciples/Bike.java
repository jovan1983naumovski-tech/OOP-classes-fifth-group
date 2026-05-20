package oopprinciples;

public class Bike extends Vechicle {
    int numberOfMiroros;

    public Bike(int speed,String color, int numberOflights,int numberOfMiroros){
        super(speed,color);
        this.numberOfMiroros = numberOfMiroros;
    }

    public Bike(){

    }
    //seter
    public void setNumberOfMiroros(int numberOfMiroros) {
        this.numberOfMiroros = numberOfMiroros;
    }
    //geter

    public int getNumberOfMiroros() {
        return numberOfMiroros;
    }

    @Override
    public String fuelType(){
        return "fuel type petrol";
    }
}

