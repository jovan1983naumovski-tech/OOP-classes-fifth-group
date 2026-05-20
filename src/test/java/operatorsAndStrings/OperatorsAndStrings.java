package operatorsAndStrings;

import org.junit.Test;
import static org.junit.Assert.*;

public class OperatorsAndStrings {

    // Основни математички операции
    int additionOfTwoNumbersWithParams(int x, int y) {
        return x + y;
    }

    int subtractionOfTwoNumbers(int x, int y) {
        return x - y;
    }

    int multiplicationOfTwoNumbers(int x, int y) {
        return x * y;
    }

    int divisionOfTwoNumbers(int x, int y) {
        return x / y;
    }

    boolean BoolMethodEdnakvo(int x, int y) {
        return x == y;
    }

    boolean PogolemoOd(int x, int y) {
        return x > y;
    }

    boolean PomaloOd(int x, int y) {
        return x < y;
    }

    @Test
    public void testEdnakvo() {
        assertTrue(BoolMethodEdnakvo(10, 10));
        assertFalse(BoolMethodEdnakvo(10, 20));
    }

    @Test
    public void testPomaloOd() {
        assertTrue(PomaloOd(10, 20));
        assertFalse(PomaloOd(20, 10));
    }

    @Test
    public void testPogolemoOd() {
        assertTrue(PogolemoOd(20, 10));
        assertFalse(PogolemoOd(5, 10));

    }

    void swapTwoNumbers ( int num1, int num2){
        int temp;

        System.out.println("Before swap -> num1: " + num1 + ", num2: " + num2);

        temp = num1;
        num1 = num2;
        num2 = temp;

        System.out.println("After swap -> num1: " + num1 + ", num2: " + num2);
    }

    @Test
    public void swapTwoNumbersTest() {
        swapTwoNumbers(10, 20);
    }

    @Test
    public void incrementDecrementTest() {
        int x = 10;

        System.out.println("Before increment: " + x);

        x++;
        System.out.println("After increment: " + x);

        x--;
        System.out.println("After decrement: " + x);

        x += 5;
        assertEquals(15, x);

        x -= 5;
        assertEquals(10, x);

        x *= 5;
        assertEquals(50, x);

        x /= 5;
        assertEquals(10, x);

        for (int i = 0; i < 10; i++) {
            System.out.println("increment: " + i);
        }

        for (int i = 10; i > 0; i--) {
            System.out.println("decrement: " + i);
        }
    }

    @Test
    public void comparisonOperatorsTest() {
        int num1 = 10;
        int num2 = 10;
        int num3 = 30;

        assertTrue(num1 == num2);
        assertTrue(num1 != num3);
        assertTrue(num3 > num1);
        assertTrue(num1 < num3);
        assertTrue(num1 >= num2);
        assertTrue(num1 <= num2);
        assertTrue(num1 <= num3);
    }

    @Test
    public void logicalOperators() {
        int num1 = 10;
        int num2 = 10;
        int num3 = 30;

        if (num1 == 10 || num2 == 12)
            System.out.println("This text will be printed if num1 OR num2 is 10 or 12");

        if (num1 == 10 && num2 == 12)
            System.out.println("This text will be printed if num1 AND num2 meet the condition");

        if (num1 != 20) {
            System.out.println("number 1 does not have value 20");
        }
    }

    @Test
    public void stringTest() {
        int x = 10;
        int y = 20;
        int sum = x + y;

        String m = "10";
        String n = "10";

        System.out.println("this is the sum of x and y " + sum); // 30
        System.out.println(m + n); // "1010"

        String phrase = "Creative Hub";
        String phraseSame = "Creative Hub";
        String phraseUppercase = "CREATIVE HUB 123!";
        String phraseLowerCase = "creative hub 123!";

        String string1 = "Creative";
        String string2 = "Hub";
        String finalString = string1 + " " + string2;

        String param1="Creative";
        String param2= "hub";



        assertEquals("Creative Hub", finalString);
        assertEquals(12, phrase.length());

        System.out.println(phraseUppercase.toLowerCase());
        assertEquals("CREATIVE HUB 123!", phraseLowerCase.toUpperCase());
        assertEquals("creative hub 123!", phraseUppercase.toLowerCase());

        assertEquals(3, phrase.indexOf('a'));
        assertTrue(phrase.equals(phraseSame));
        assertTrue(phraseLowerCase.equalsIgnoreCase(phraseUppercase));



    }

    String HomeWork(String string1, String string2) {
        return string1.toUpperCase() + " " + string2.toUpperCase();
    }

    @Test
    public void HomeWork(){
        String string1 = "CreaTiVe";
        String string2 = "huB";

        assertEquals("CREATIVE HUB",string1.toUpperCase()+' '+string2.toUpperCase());


    }

    void swapTwoNumbers2(int num1,int num2) {
        int temp;

        System.out.println("Before swap-> num1:" + num1  + ", num2:" + num2);
        temp = num1;
        num1 = num2;
        num2 = temp;

        System.out.println("Before swap-> num1:" + num1  + ",num2:" + num2);

    }


    @Test
    public void swapTwoNumbersTest2(){
        swapTwoNumbers2(10,20);

    }




    }






