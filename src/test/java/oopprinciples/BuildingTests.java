package oopprinciples;

import oopprinciples.building.Apartment;
import oopprinciples.building.House;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class BuildingTests {

    Apartment apartment1 = new Apartment();
    Apartment apartment2 = new Apartment(65, 4, 1, true, "3rd floor");

    House house1 = new House();
    House house2 = new House(180, 7, 3, true, 250);

    @Test
    public void apartmentTest() {

        apartment1.setSquareMeters(70);
        apartment1.setNumberOfRooms(4);
        apartment1.setNumberOfTerraces(2);
        apartment1.setHasAlarm(true);
        apartment1.setFloor("2nd floor");

        assertEquals(70, apartment1.getSquareMeters());
        assertEquals(4, apartment1.getNumberOfRooms());
        assertEquals(2, apartment1.getNumberOfTerraces());
        assertEquals(true, apartment1.getHasAlarm());
        assertEquals("2nd floor", apartment1.getFloor());
        assertEquals("Building process time of the apartment is estimated to be around 1 and a half years",
                apartment1.buildingProcessTime());

        assertEquals(65, apartment2.getSquareMeters());
        assertEquals(4, apartment2.getNumberOfRooms());
        assertEquals(1, apartment2.getNumberOfTerraces());
        assertEquals(true, apartment2.getHasAlarm());
        assertEquals("3rd floor", apartment2.getFloor());
        assertEquals("Building process time of the apartment is estimated to be around 1 and a half years",
                apartment2.buildingProcessTime());
    }

    @Test
    public void houseTest() {

        house1.setSquareMeters(95);
        house1.setNumberOfRooms(5);
        house1.setNumberOfTerraces(3);
        house1.setHasAlarm(false);
        house1.setYardSquareMeters(800);

        assertEquals(95, house1.getSquareMeters());
        assertEquals(5, house1.getNumberOfRooms());
        assertEquals(3, house1.getNumberOfTerraces());
        assertEquals(false, house1.getHasAlarm());
        assertEquals(800, house1.getYardSquareMeters());
        assertEquals("Building process time of the house is estimated to be around 8 months",
                house1.buildingProcessTime());

        assertEquals(180, house2.getSquareMeters());
        assertEquals(7, house2.getNumberOfRooms());
        assertEquals(3, house2.getNumberOfTerraces());
        assertEquals(true, house2.getHasAlarm());
        assertEquals(250, house2.getYardSquareMeters());
        assertEquals("Building process time of the house is estimated to be around 8 months",
                house2.buildingProcessTime());
    }
}