package oopprinciples.building;

public class Apartment extends Building {

    String floor;


    public Apartment(int squareMeters, int numberOfRooms, int numberOfTerraces, boolean hasAlarm, String floor) {
        super(squareMeters, numberOfRooms, numberOfTerraces, hasAlarm);
        this.floor = floor;
    }
    public Apartment() {
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }
    public String getFloor() {
        return floor;
    }

    @Override
    public String buildingProcessTime() {  // точниот метод од Building
        return "Building process time of the apartment is estimated to be around 1 and a half years";
    }
}





