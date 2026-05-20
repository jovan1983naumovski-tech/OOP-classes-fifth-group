package oopprinciples.animal;

public abstract class Animal {

    int age;
    String color,name,type;

    public Animal(int age,String color,String name,String type){
        this.age= age;
        this.color = color;
        this.name = name;
        this.type = type;

    }
    public Animal(){

    }
    public void setAge(int age){
        this.age= age;
    }
    public void setColor(String color){
        this.color= color;
    }
    public void setName(String name){
        this.name= name;
    }
    public void setType(String type){
        this.type= type;
    }


    public int gatAge(){

        return age;
    }
    public String gatColor(){

        return color;
    }
    public String gatName(){
        if(name.length()>25){
            throw new IllegalArgumentException("The nameof the animal must not be bigger than 25  characters");
        }

        return name;
    }
    public String getType(){

        return type;
    }

    public String eat(){

        return "The animal is eating";
    }



}
