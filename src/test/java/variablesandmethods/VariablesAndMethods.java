package variablesandmethods;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class VariablesAndMethods {

    int x = 10;
    int y = 1;
    int z = 1;

    byte byteVar = 120;
    short shortVar = 10000;
    int intVar = 20000;
    long longVar = 9999999;

    float floatvar = 3.14f;
    double doubleVar = 3.14;

    char charVar = '!';
    char charVar1 = 'a';
    char charVar2 = '1';
    char charVar3 = '1';

    boolean booleanVarTrue = true;
    boolean booleanVarFalse = false;

    int additionOfTwoNumbersWithoutParams() {
        int x = 10;
        int y = 20;
        return x + y;
    }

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

    char returnTheChar(char c){
        return c;

    }
    void printSomeText() {
        System.out.println("text");
    }
    @Test
    public void returnTheCharTest(){
        assertEquals('X', returnTheChar('X'));
    }
    @Test
    public void testPrintX() {
        System.out.println(x);
    }

    @Test
    public void test1() {
        System.out.println(y + z);
        System.out.println(charVar2 + charVar3);
    }

    @Test
    public void test2() {
        System.out.println(additionOfTwoNumbersWithoutParams());

        System.out.println(additionOfTwoNumbersWithParams(10, 20));
        System.out.println(additionOfTwoNumbersWithParams(100, 200));
        System.out.println(additionOfTwoNumbersWithParams(1, 2));
        System.out.println(x + y);
    }

    @Test
    public void test3() {
        int x = 10;
        int y = 20;

        System.out.println(10 + 20);
        System.out.println(x + y);
        System.out.println(additionOfTwoNumbersWithParams(5, 5) + additionOfTwoNumbersWithParams(10, 10));
        System.out.println(x + additionOfTwoNumbersWithParams(10, 10));

        System.out.println(x + floatvar);
        System.out.println(x + charVar3);
    }



    @Test
    public void test4() {
        printSomeText();
    }


    @Test
    public void test5() {
        System.out.println(additionOfTwoNumbersWithParams(10, 10));
        assertEquals(20,additionOfTwoNumbersWithParams(10,10));
    }

    @Test
    public void test6() {
        System.out.println(subtractionOfTwoNumbers(30, 10));
        assertEquals(20,subtractionOfTwoNumbers(30,10));
    }

    @Test
    public void test7() {
        System.out.println(multiplicationOfTwoNumbers(2, 10));
        assertEquals(20,multiplicationOfTwoNumbers(2, 10));
    }

    @Test
    public void test8() {
        System.out.println(divisionOfTwoNumbers(40, 2));
        assertEquals(20,divisionOfTwoNumbers(40, 2));
    }

    @Test
    public void test25() {
        System.out.println(multiplicationOfTwoNumbers(2, 10));
        assertEquals("ovoj rezultat ne e vo red",20,multiplicationOfTwoNumbers(2, 10));
    }
}

