package oopprinciples.animal;

public class Dog extends Animal{
    boolean isTrained;

    public Dog(int age, String color, String type, String name,boolean isTrained){
        super(age,color,name,type);
        this.isTrained = isTrained;
    }

    public Dog(){

    }

    public void setTrained(boolean isTrained){
        this.isTrained = isTrained;
    }

    public boolean getIsTrained(){
        return isTrained;
    }



}
