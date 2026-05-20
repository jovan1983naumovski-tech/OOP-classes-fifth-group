package oopprinciples;

import oopprinciples.calculator.Calculator;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CalculatorTests {
    //objekt kreiran so poln konstruktor
    Calculator calculator1 = new Calculator(20,10); // objekt so poln konstruktor

    //objekt kreiran so prazni vrednosti
    Calculator calculator2 = new Calculator(); //objekt so prazen konstruktor kade num1 i num2 atributite nemaast vrednosti
    //ke treba da gi setirame vrednostite preku seterite

    @Test
    public void calculatorTest(){
        assertEquals(20,calculator1.getNum1());
        assertEquals(10,calculator1.getNum2());

        assertEquals(30,calculator1.calculations("+"));
        assertEquals(10,calculator1.calculations("-"));
        assertEquals(200,calculator1.calculations("*"));
        assertEquals(2,calculator1.calculations("/"));

        calculator2.setNum1(100); // num1 = 100
        calculator2.setNum2(50); // num2 = 50

        assertEquals(100,calculator2.getNum1());
        assertEquals(50,calculator2.getNum2());

        assertEquals(150,calculator2.calculations("+"));
        assertEquals(50,calculator2.calculations("-"));
        assertEquals(5000,calculator2.calculations("*"));
        assertEquals(2,calculator2.calculations("/"));




    }

}

