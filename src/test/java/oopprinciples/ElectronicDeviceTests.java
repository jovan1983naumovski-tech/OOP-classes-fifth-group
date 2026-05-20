package oopprinciples;

import oopprinciples.electronicDevice.ElectronicDevice;
import oopprinciples.electronicDevice.Laptop;
import oopprinciples.electronicDevice.Smartphone;
import org.junit.Test;

import static org.junit.Assert.*;

public class ElectronicDeviceTests {

    Laptop laptop1 = new Laptop();
    Laptop laptop2 = new Laptop("Компјутер", "Lenovo", "pro", "black", 900, true, false);

    Smartphone smartphone1 = new Smartphone();
    Smartphone smartphone2 = new Smartphone("Телефон", "Iphone", "17pro", "black", 1000, 2);

    @Test
    public void laptopTest(){
        laptop1.setName("kompjuter444");
        laptop1.setBrand("Asus");
        laptop1.setModel("proModel");
        laptop1.setColor("grey");
        laptop1.setPrice(950);
        laptop1.setHaveKeyboardWithNumPad(true);

        assertEquals("kompjuter444", laptop1.getName());
        assertEquals("Asus", laptop1.getBrand());
        assertEquals("proModel", laptop1.getModel());
        assertEquals("grey", laptop1.getColor());
        assertEquals(950, laptop1.getPrice());
        assertTrue(laptop1.getHaveKeyboardWithNumPad());
        assertEquals("The laptop Asus proModel is unlocked", laptop1.unlockingDevice());

        assertEquals("Компјутер", laptop2.getName());
        assertEquals("Lenovo", laptop2.getBrand());
        assertEquals("pro", laptop2.getModel());
        assertEquals("black", laptop2.getColor());
        assertEquals(900, laptop2.getPrice());
        assertFalse(laptop2.getHaveKeyboardWithNumPad());
        assertEquals("The laptop Lenovo pro is unlocked", laptop2.unlockingDevice());
    }

    @Test
    public void SmartphoneTest(){
        smartphone1.setName("brcalo");
        smartphone1.setBrand("Samsung");
        smartphone1.setModel("XS");
        smartphone1.setColor("black");
        smartphone1.setPrice(800);
        smartphone1.setNumberOfCards(2);

        assertEquals("brcalo", smartphone1.getName());
        assertEquals("Samsung", smartphone1.getBrand());
        assertEquals("XS", smartphone1.getModel());
        assertEquals("black", smartphone1.getColor());
        assertEquals(800, smartphone1.getPrice());
        assertEquals(2, smartphone1.getNumberOfCards());
        assertEquals("This smartphone Samsung XS is unlocked", smartphone1.unlockingDevice());


        assertEquals("Телефон", smartphone2.getName());
        assertEquals("Iphone", smartphone2.getBrand());
        assertEquals("17pro", smartphone2.getModel());
        assertEquals("black", smartphone2.getColor());
        assertEquals(1000, smartphone2.getPrice());
        assertEquals(2, smartphone2.getNumberOfCards());
        assertEquals("This smartphone Iphone 17pro is unlocked", smartphone2.unlockingDevice());
    }

}