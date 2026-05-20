package selectiondecesionrepetitionarray;

import org.junit.Test;
import static org.junit.Assert.*;

public class Selections {

    String animalSelector(String animal) {
        if (animal.equals("Dog")) {
            return animal;
        } else if (animal.equals("Cat")) {
            return animal;
        } else if (animal.equals("Elephant")) {
            return animal;
        }
        return "unknown";
    }

    String ifNumberIsPositiveOrNegative(int number) {
        if (number > 0) {
            return "positive number";
        } else if (number < 0) {
            return "negative number";
        } else {
            return "error";
        }
    }

    String isEmptyOrNot(String text) {
        if (text.isEmpty()) {
            return "string is empty";
        } else {
            return "string is not empty";
        }
    }

    String ifAPersonIsEligibleToVote(int age) {
        if (age >= 18) {
            return "person is eligible to vote";
        } else {
            return "person is not eligible to vote";
        }
    }

    String ifACharacterIsVowelOrConsonant(char ch) {
        char lowerCh = Character.toLowerCase(ch);
        if (Character.isLetter(ch)) {
            if (lowerCh == 'a' || lowerCh == 'e' || lowerCh == 'i' || lowerCh == 'o' || lowerCh == 'u') {
                return "vowel";
            } else {
                return "consonant";
            }
        } else {
            return "not a letter";
        }
    }

    String addAbbreviationFormalTitle(String name, String gender, boolean isMarried) {
        if (gender.equalsIgnoreCase("male")) {
            return "Mr." + name;
        } else if (gender.equalsIgnoreCase("female")) {
            if (isMarried) {
                return "Mrs." + name;
            } else {
                return "Ms." + name;
            }
        } else {
            return "error";
        }
    }

    boolean isNumberEven(int num) {
        return num % 2 == 0;
    }

    String daysOfTheWeekIfElse(int day) {
        if (day == 1) return "Monday";
        else if (day == 2) return "Tuesday";
        else if (day == 3) return "Wednesday";
        else if (day == 4) return "Thursday";
        else if (day == 5) return "Friday";
        else if (day == 6) return "Saturday";
        else if (day == 7) return "Sunday";
        else return "error";
    }

    String daysOfTheWeekSwitchCase(int day) {
        switch (day) {
            case 1:
                return "Monday";
            case 2:
                return "Tuesday";
            case 3:
                return "Wednesday";
            case 4:
                return "Thursday";
            case 5:
                return "Friday";
            case 6:
                return "Saturday";
            case 7:
                return "Sunday";
            default:
                return "error";
        }
    }

    String priceOfTheTicket(int age, int isStudent) {
        if (age < 5) {
            return "free ticket";
        } else if (age >= 5 && age <= 17) {
            return "child ticket";
        } else if (isStudent ==1 && age >18 && age < 24) {
            return "10%off";
        } else if (age >= 18 && age < 64) {
            return "adult ticket";
        } else {
            return "senior ticket";
        }
    }

    @Test
    public void isEmptyOrNotTest() {
        assertEquals("string is empty", isEmptyOrNot(""));
        assertEquals("string is not empty", isEmptyOrNot("Hello"));
        assertEquals("string is not empty", isEmptyOrNot("123"));
    }

    @Test
    public void priceOfTheTicketTest(){
        assertEquals("free ticket", priceOfTheTicket(4,0));
        assertEquals("child ticket", priceOfTheTicket(8,0));
        assertEquals("10%off", priceOfTheTicket(19, 1));
        assertEquals("adult ticket", priceOfTheTicket(42,0));
        assertEquals("senior ticket", priceOfTheTicket(68,0));


    }

    @Test
    public void addAbbreviationFormalTitleTest() {
        assertEquals("Mr.Martin", addAbbreviationFormalTitle("Martin","male",true));
        assertEquals("Mrs.Simona", addAbbreviationFormalTitle("Simona","female",true));
        assertEquals("Ms.Angelina", addAbbreviationFormalTitle("Angelina","female",false));
        assertEquals("error", addAbbreviationFormalTitle("Angelina","random",false));
    }

    @Test
    public void ifACharacterIsVowelOrConsonantTest() {
        assertEquals("consonant", ifACharacterIsVowelOrConsonant('d'));
        assertEquals("vowel", ifACharacterIsVowelOrConsonant('a'));
        assertEquals("consonant", ifACharacterIsVowelOrConsonant('g'));
    }

    @Test
    public void ifAPersonIsEligibleToVoteTest() {
        assertEquals("person is eligible to vote", ifAPersonIsEligibleToVote(26));
        assertEquals("person is not eligible to vote", ifAPersonIsEligibleToVote(16));
    }

    @Test
    public void animalSelectorTest() {
        assertEquals("Dog", animalSelector("Dog"));
        assertEquals("Cat", animalSelector("Cat"));
        assertEquals("Elephant", animalSelector("Elephant"));
    }

    @Test
    public void isNumberEvenTest() {
        assertTrue(isNumberEven(10));
        assertFalse(isNumberEven(11));
    }

    @Test
    public void IsPositiveOrNegativeTest() {
        assertEquals("positive number", ifNumberIsPositiveOrNegative(10));
        assertEquals("negative number", ifNumberIsPositiveOrNegative(-5));
        assertEquals("error", ifNumberIsPositiveOrNegative(0));
    }

    @Test
    public void daysOfTheWeekIfElseTest() {
        assertEquals("Monday", daysOfTheWeekIfElse(1));
        assertEquals("Tuesday", daysOfTheWeekIfElse(2));
        assertEquals("Wednesday", daysOfTheWeekIfElse(3));
        assertEquals("Thursday", daysOfTheWeekIfElse(4));
        assertEquals("Friday", daysOfTheWeekIfElse(5));
        assertEquals("Saturday", daysOfTheWeekIfElse(6));
        assertEquals("Sunday", daysOfTheWeekIfElse(7));
        assertEquals("error", daysOfTheWeekIfElse(0));
        assertEquals("error", daysOfTheWeekIfElse(8));
    }

    @Test
    public void daysOfTheWeekSwitchCaseTest() {
        assertEquals("Monday", daysOfTheWeekSwitchCase(1));
        assertEquals("Tuesday", daysOfTheWeekSwitchCase(2));
        assertEquals("Wednesday", daysOfTheWeekSwitchCase(3));
        assertEquals("Thursday", daysOfTheWeekSwitchCase(4));
        assertEquals("Friday", daysOfTheWeekSwitchCase(5));
        assertEquals("Saturday", daysOfTheWeekSwitchCase(6));
        assertEquals("Sunday", daysOfTheWeekSwitchCase(7));
        assertEquals("error", daysOfTheWeekSwitchCase(0));
        assertEquals("error", daysOfTheWeekSwitchCase(8));
    }
}