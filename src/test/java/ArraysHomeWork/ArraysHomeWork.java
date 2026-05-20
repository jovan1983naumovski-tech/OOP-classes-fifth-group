package ArraysHomeWork;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertArrayEquals;

public class ArraysHomeWork {

    @Test
    public void IntegerArraysElements() {

        int[] arrayIntegers = {1,3,5,7,9,2,4,6,8,10};

        assertEquals(5, arrayIntegers[2]);
    }

    public String najdolgiZborovi(String[] zborovi) {

        String najdolgi = zborovi[0];

        for (int i = 1; i < zborovi.length; i++) {
            if (zborovi[i].length() > najdolgi.length()) {
                najdolgi = zborovi[i];
            }
        }

        return najdolgi;
    }

    public int najdiNajgolem(int[] broj) {

        int max = broj[0];

        for (int i = 1; i < broj.length; i++) {
            if (broj[i] > max) {
                max = broj[i];
            }
        }

        return max;
    }

    public void pecatiObratno(int[] broevi) {

        for (int i = broevi.length - 1; i >= 0; i--) {
            System.out.println(broevi[i]);
        }
    }

    public void pecatiParni(int[] broevi) {

        for (int i = 0; i < broevi.length; i++) {
            if (broevi[i] % 2 == 0) {
                System.out.println(broevi[i]);
            }
        }
    }

    public void mnozenjeSoSedum() {

        int number = 7;

        for (int i = 1; i <= 10; i++) {
            System.out.println(i + " * " + number + " = " + (i * number));
        }
    }

    public int sum(int[] niza) {
        return niza[3] + niza[4] + niza[5];
    }

    public static int[] table7() {

        int[] result = new int[10];

        for (int i = 0; i < 10; i++) {
            result[i] = (i + 1) * 7;
        }

        return result;
    }

    public static int najdiDuplikat(int[] niza) {
        for (int i = 0; i < niza.length; i++) {
            for (int j = i + 1; j < niza.length; j++) {
                if (niza[i] == niza[j]) {
                    return niza[i];
                }
            }
        }
        return -1;
    }

    @Test
    public static void main(String[] args) {
        int[] arr = {2, 5, 6, 4, 5};
        System.out.println(najdiDuplikat(arr));
    }

    @Test
    public void test7() {

        int[] expected = {7, 14, 21, 28, 35, 42, 49, 56, 63, 70};

        assertArrayEquals(expected, ArraysHomeWork.table7());
    }

    @Test
    public void sumOfThreeNumbersTest() {

        int[] niza = {5,8,2,10,6,1,15,11,21,31};

        int rezultat = sum(niza);

        assertEquals(17, rezultat);
    }

    @Test
    public void najdiNajgolemTest() {

        int[] niza = {2,3,5,7,9,8,1};

        assertEquals(9, najdiNajgolem(niza));
    }

    @Test
    public void testNajdolgiZborovi() {

        String[] zborovi = {"kod","kodiranje","test","testiranje"};

        assertEquals("testiranje", najdolgiZborovi(zborovi));
    }

    @Test
    public void testPecatiObratno() {

        int[] i = {1,2,3,4,5};

        pecatiObratno(i);
    }

    @Test
    public void testPecatiParni() {

        int[] broevi = {2,5,9,10};

        pecatiParni(broevi);
    }
}