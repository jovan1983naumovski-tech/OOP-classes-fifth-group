package oopprinciples.inhabitatPlace;

public class inhabitatPlace {
    String name,major;
    int population;

    public inhabitatPlace(String name,int population,String major){
        this.name=name;
        this.population=population;
        this.major = major;
    }


    public inhabitatPlace(){

    }
    public void setName(String name) {
        this.name = name;
    }
    public void setPopulation(int population) {
        this.population = population;
    }
    public void setMajor(String major) {
        this.major = major;
    }
    public String getName() {
        return name;
    }
    public int getPopulation() {
        return population;
    }
    public String getMajor() {
        return major;
    }
    public String drinkMilk(){
        return "People from the inhabitated place drink milk";
    }

}
