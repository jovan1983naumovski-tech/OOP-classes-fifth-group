package oopprinciples;

public class Vechicle {
    //atributi
    int speed;
    String color;
    //konstruktor poln
    public Vechicle (int speed,String color){
        this.speed = speed;
        this.color = color;
    }
    //konstruktor prazen
    public Vechicle () {

    }
    //seteri
    public void  setSpeed(int speed){
        this.speed = speed ;
    }
    public void setColor(String color){
        this.color = color;
    }
    //geteri
    public int getSpeed() {
        return speed;
    }
    public String getColor() {
        return color;
    }

    public String fuelType(){
        return "fuel type";
    }
}
