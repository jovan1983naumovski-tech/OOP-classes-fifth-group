package oopprinciples;

import oopprinciples.animal.Bird;
import oopprinciples.animal.Dog;
import org.junit.Test;

import static org.junit.Assert.*;

public class AnimalTest {

    Bird bird1 = new Bird (10,"yellow","nimf parrot","Suki","rouded");
    Bird bird2 = new Bird();

    Dog dog1 = new Dog(7,"grey","Sharplaninec","Sarko",true);
    Dog dog2 = new Dog ();

    @Test
    public void testBirds(){
        assertEquals(10, bird1.gatAge());
        assertEquals("yellow", bird1.gatColor());
        assertEquals("Suki" , bird1.gatName());
        assertEquals("nimf parrot" , bird1.getType());
        assertEquals("rouded" , bird1.getbeakType());

        bird2.setAge(5);
        bird2.setColor("blue");
        bird2.setName("Palce");
        bird2.setType("Budgie");
        bird2.setbeakType("Straight");

        assertEquals(5, bird2.gatAge());
        assertEquals("blue", bird2.gatColor());
        assertEquals("Palce" , bird2.gatName());
        assertEquals("Budgie" , bird2.getType());
        assertEquals("Straight" , bird2.getbeakType());

    }

    @Test
    public void testDogs(){

        assertEquals(7, dog1.gatAge());
        assertEquals("grey", dog1.gatColor());
        assertEquals("Sarko" , dog1.gatName());
        assertEquals("Sharplaninec" , dog1.getType());
        assertTrue(dog1.getIsTrained());

       dog2.setAge(5);
       dog2.setColor("brown");
       dog2.setName("Peki");
       dog2.setType("chiwawa");
       dog2.setTrained(false);

        assertEquals(5, dog2.gatAge());
        assertEquals("brown", dog2.gatColor());
        assertEquals("Peki" , dog2.gatName());
        assertEquals("chiwawa" , dog2.getType());
        assertFalse(dog2.getIsTrained());
    }
}
