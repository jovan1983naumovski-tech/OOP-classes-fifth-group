package oopprinciples;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class VechicleTests {

    Car car1 = new Car();
    Car car2 = new Car(200, "yellow", 8);

    Bike bike1 = new Bike();
    Bike bike2 = new Bike(250, "orange", 2, 4);

    //car testovi
    @Test //go popolnuvame prazniot
    public void carTest() {
        car1.setSpeed(180);
        car1.setColor("brown");
        car1.setNumberOflights(4);

        assertEquals(180, car1.getSpeed());
        assertEquals("brown", car1.getColor());
        assertEquals(4, car1.getNumberOflights());
        assertEquals("This Car is diesel", car2.fuelType());

        assertEquals(200, car2.getSpeed());
        assertEquals("yellow", car2.getColor());
        assertEquals(8, car2.getNumberOflights());
        assertEquals("This Car is diesel", car2.fuelType());

    }
    @Test// go popolnuvame prazniot
    public void bikeTest() {
        bike1.setSpeed(190);
        bike1.setColor("grey");
        bike1.setNumberOfMiroros(2);

        assertEquals(190, bike1.getSpeed());
        assertEquals("grey", bike1.getColor());
        assertEquals(2, bike1.getNumberOfMiroros());
        assertEquals("fuel type petrol", bike1.fuelType());

        assertEquals(250, bike2.getSpeed());
        assertEquals("orange", bike2.getColor());
        assertEquals(4, bike2.getNumberOfMiroros());
        assertEquals("fuel type petrol", bike2.fuelType());
    }
}