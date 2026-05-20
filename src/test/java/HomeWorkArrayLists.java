import org.junit.Test;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class HomeWorkArrayLists {


    public char getFifthChar(String str) {
        return str.charAt(4);
    }

    @Test
    public void testGetFifthChar() {
        assertEquals('t', getFifthChar("Creative hub"));
    }


    @Test
    public void testParseStringToInteger() {
        String num1 = "24";
        String num2 = "67";

        int parsedNum1 = Integer.parseInt(num1);
        int parsedNum2 = Integer.parseInt(num2);

        assertEquals(24, parsedNum1);
        assertEquals(67, parsedNum2);
    }


    public int countSpaces(String str) {
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') {
                count++;
            }
        }
        return count;
    }

    @Test
    public void testCountSpaces() {
        assertEquals(4, countSpaces("Creative Hub Software Testing Academy"));
    }


    public int countTrueValues(String s1, String s2, String s3) {
        ArrayList<Boolean> boolList = new ArrayList<>();
        boolList.add(Boolean.valueOf(s1));
        boolList.add(Boolean.valueOf(s2));
        boolList.add(Boolean.valueOf(s3));

        int count = 0;
        for (Boolean b : boolList) {
            if (b) {
                count++;
            }
        }
        return count;
    }

    @Test
    public void testCountTrueValues() {
        assertEquals(1, countTrueValues("true", "truee", "mrue"));
    }


    public static ArrayList<Integer> filterOddNumbers(int a, int b, int c, int d, int e) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(a, b, c, d, e));
        numbers.removeIf(n -> n % 2 == 0);
        return numbers;
    }

    @Test
    public void testFilterOddNumbers() {
        ArrayList<Integer> result = filterOddNumbers(1, 2, 3, 4, 5);
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 3, 5));
        assertEquals(expected, result);
    }

    @Test
    public void testAllEven() {
        ArrayList<Integer> result = filterOddNumbers(2, 4, 6, 8, 10);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testAllOdd() {
        ArrayList<Integer> result = filterOddNumbers(1, 3, 5, 7, 9);
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 3, 5, 7, 9));
        assertEquals(expected, result);
    }
}