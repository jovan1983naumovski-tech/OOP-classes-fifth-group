package oopprinciples;

import oopprinciples.inhabitatPlace.City;
import oopprinciples.inhabitatPlace.Village;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class InhabitatPlaceTests {

    City city1 = new City();
    City city2 = new City("Bitola", 86528, "Toni K", false, 3);

    Village village1 = new Village();
    Village village2 = new Village("Nikiforovo", 59, "Stanko", true);

    @Test
    public void cityTest() {
        city1.setName("Skopje");
        city1.setPopulation(611000);
        city1.setMajor("Orce G");
        city1.setCapitalCity(true);
        city1.setNumberOfBulevars(10);

        assertEquals("Skopje", city1.getName());
        assertEquals(611000, city1.getPopulation());
        assertEquals("Orce G", city1.getMajor());
        assertTrue(city1.getIsCapitalCity());
        assertEquals(10, city1.getNumberOfBulevars());
    }

    @Test
    public void villageTest() {
        village1.setName("Mariovo");
        village1.setPopulation(20);
        village1.setMajor("Itar Pejo");
        village1.setHasTradition(true);

        assertEquals("Mariovo", village1.getName());
        assertEquals(20, village1.getPopulation());
        assertEquals("Itar Pejo", village1.getMajor());
        assertTrue(village1.getHasTradition());
    }
}