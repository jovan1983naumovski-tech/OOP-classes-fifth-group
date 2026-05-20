package selectiondecesionrepetitionarray;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class vezbi {

    String daysOfTheWeek(int day) {
        if (day == 1) {
            return "Monday";
        } else if (day == 2) {
            return "Tuesday";
        } else if (day == 3) {
            return "Wednesday";
        } else if (day == 4) {
            return "Thursday";
        } else if (day == 5) {
            return "Friday";
        } else if (day == 6) {
            return "Saturday";
        } else if (day == 7) {
            return "Sunday";
        } else {
            return "error";
        }
    }

    String isChildTeenOraddult(int age) {
        if (age < 13) {
            return "child";
        } else if (age > 13 && age < 19) {
            return "teen";
        } else {
            return "adult";
        }
    }

    String gradeFromPoints(int points) {
        if (points >= 90 && points <= 100) {
            return "A";
        } else if (points >= 80 && points <= 89) {
            return "B";
        } else if (points >= 70 && points <= 79) {
            return "C";
        } else if (points >= 60 && points <= 69) {
            return "D";
        } else {
            return "F";
        }
    }

    public String addAbbreviationFormatTittle(String name, String gender, boolean isMarried) {
        if (gender.equalsIgnoreCase("male")) {
            return "Mr. " + name;
        } else if (gender.equalsIgnoreCase("female")) {
            if (isMarried) {
                return "Mrs. " + name;
            } else {
                return "Ms. " + name;
            }
        } else {
            return "error";
        }
    }

    @Test
    public void gradeFromPointsTest() {
        assertEquals("A", gradeFromPoints(95));
        assertEquals("B", gradeFromPoints(85));
        assertEquals("C", gradeFromPoints(75));
        assertEquals("D", gradeFromPoints(65));
        assertEquals("F", gradeFromPoints(50));
    }

    @Test
    public void isChildTeenOraddultTest() {
        assertEquals("child", isChildTeenOraddult(12));
        assertEquals("teen", isChildTeenOraddult(16));
        assertEquals("teen", isChildTeenOraddult(26));
    }

    @Test
    public void testDaysOfTheWeek() {
        assertEquals("Monday", daysOfTheWeek(1));
        assertEquals("Tuesday", daysOfTheWeek(2));
        assertEquals("Wednesday", daysOfTheWeek(3));
        assertEquals("Thursday", daysOfTheWeek(4));
        assertEquals("Friday", daysOfTheWeek(5));
        assertEquals("Saturday", daysOfTheWeek(6));
        assertEquals("Sunday", daysOfTheWeek(7));

        assertEquals("error", daysOfTheWeek(0));
        assertEquals("error", daysOfTheWeek(8));
    }

    @Test
    public void addAbbreviationFormatTittleTest() {
        assertEquals("Mr. Martin", addAbbreviationFormatTittle("Martin", "male", true));
        assertEquals("Mrs. Simona", addAbbreviationFormatTittle("Simona", "female", true));
        assertEquals("Ms. Angelina", addAbbreviationFormatTittle("Angelina", "female", false));

        // edge case
        assertEquals("error", addAbbreviationFormatTittle("Angelina", "random string", false));
    }
}