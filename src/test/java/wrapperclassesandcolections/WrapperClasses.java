package wrapperclassesandcolections;

import org.junit.Test;

import static org.junit.Assert.*;

public class WrapperClasses {

    @Test
    public void wrapperClassesObjects() {

        int intvar = 10;
        int intvar1 = 10;
       // int untvar2 = null;
        char charvar = 'a';


        Integer intAsObject = 10;
        Integer intAsObject1 = 20;
        Integer intAsObject2 = 10;
        Integer intAsObject3 = null;

        Long longAsObject;
        Short shortAsObject;
        Byte byteAsObject;
        Double doubleAsObject;
        Float floatAsObject;

        Boolean boolAsObject;
        Boolean boolAsObject1;
        Boolean boolAsObject2;

        Character charAsObject = 'a';
        Character charAsObject1 = 'A';
        Character charAsObject2 = '5';
        Character charAsObject3 = ' ';

        String academy = "Creative hub";
        String string1 = "Apple";
        String string2 = "Apple";
        String num1 = "10";
        String num2 = "20";

        assertEquals('a', academy.charAt(3));

        System.out.println(num1 + num2);
        System.out.println(Integer.parseInt(num1) + Integer.parseInt(num2));

        assertEquals("1020", num1 + num2);
        assertEquals(30, Integer.parseInt(num1) + Integer.parseInt(num2));

        assertTrue(intvar == intvar1);

        System.out.println("Comparison of two integer objects :" + intAsObject.compareTo(intAsObject1));
        System.out.println("Comparison of two integer objects :" + intAsObject.compareTo(intAsObject2));
        System.out.println("Comparison of two integer objects :" + intAsObject1.compareTo(intAsObject));

        System.out.println("Comparison of two string objects :" + academy.compareTo(string1));
        System.out.println("Comparison of two string objects :" + string1.compareTo(string2));
        System.out.println("Comparison of two string objects :" + string1.compareTo(academy));

        assertEquals(-1, intAsObject.compareTo(intAsObject1));
        assertEquals(0, intAsObject.compareTo(intAsObject2));
        assertEquals(1, intAsObject1.compareTo(intAsObject));

        assertTrue(Character.isLowerCase(charAsObject));
        assertFalse(Character.isUpperCase(charAsObject));

        assertTrue(Character.isLowerCase(charAsObject));
        assertFalse(Character.isUpperCase(charAsObject));

        assertTrue(Character.isDigit(charAsObject2));
        assertFalse(Character.isDigit(charAsObject1));

        assertTrue(Character.isLetter(charAsObject));
        assertTrue(Character.isLetter(charAsObject1));
        assertFalse(Character.isLetter(charAsObject2));

        assertTrue(Character.isSpaceChar(charAsObject3));
        assertFalse(Character.isSpaceChar(charAsObject1));

        assertTrue(Character.isSpaceChar(academy.charAt(8)));

        String boolFalse = "false";
        String boolTrue = "true";
        String randoomBool = "truee";

        boolAsObject = Boolean.valueOf(boolTrue);
        boolAsObject1  = Boolean.valueOf(boolFalse);
        boolAsObject2 = Boolean.valueOf(randoomBool);

        System.out.println(boolAsObject);
        System.out.println(boolAsObject1);
        System.out.println("....>" + boolAsObject2);


        assertTrue(boolAsObject);
        assertFalse(boolAsObject1);
        assertFalse(boolAsObject2);


    }
}